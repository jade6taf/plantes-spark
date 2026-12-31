package com.plantes.ms1

import com.plantes.contracts.{Codecs, DomainError, ImageId, ParsedImage}
import java.io.File
import org.apache.spark.sql.SparkSession

/**
 * Job MS1 : lit le manifeste et les images, valide chaque image, écrit Storage 1.
 * Usage : Main <manifest.csv> <dossier raw> <dossier de sortie>
 * Le dossier de sortie ne doit pas exister avant le lancement.
 */
object Main {
  def main(args: Array[String]): Unit = {
    val Array(manifestPath, rawRoot, outDir) = args.take(3)

    val spark = SparkSession.builder().appName("ms1-parsing").master("local[*]").getOrCreate()
    val sc = spark.sparkContext

    // Sans cette option, binaryFiles ne lit que le premier niveau (pas train/ ni test/)
    sc.hadoopConfiguration.setBoolean("mapreduce.input.fileinputformat.input.dir.recursive", true)

    // Préfixe à retirer des chemins Hadoop pour retrouver le chemin relatif
    val prefixe = new File(rawRoot).getAbsolutePath + "/"

    // (chemin relatif, label) depuis le manifeste
    val manifeste = sc.textFile(manifestPath)
      .filter(_ != Manifest.Header)
      .flatMap(Manifest.parseLine)

    // (chemin relatif, résultat du décodage) depuis les fichiers
    val images = sc.binaryFiles(rawRoot).map { case (cheminComplet, flux) =>
      val relatif = cheminComplet.stripPrefix("file:").stripPrefix(prefixe)
      (relatif, Images.decoder(flux.open()))
    }

    // Jointure : une image absente du manifeste, ou une ligne sans image, est ignorée
    val resultats = manifeste.join(images).map[Either[DomainError, ParsedImage]] {
      case (relatif, (label, decodage)) =>
        decodage match {
          case Right((largeur, hauteur, canaux)) =>
            Right(ParsedImage(ImageId.of(relatif), relatif, label, largeur, hauteur, canaux))
          case Left(raison) =>
            Left(DomainError.UnreadableImage(relatif, raison))
        }
    }

    resultats
      .flatMap {
        case Right(fiche) => Some(Codecs.encodeLine(fiche))
        case Left(_)      => None
      }
      .saveAsTextFile(outDir)

    resultats
      .flatMap {
        case Left(erreur) => Some(erreur.toString)
        case Right(_)     => None
      }
      .saveAsTextFile(outDir + "/_rejects")

    spark.stop()
  }
}
