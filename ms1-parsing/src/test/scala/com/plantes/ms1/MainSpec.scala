package com.plantes.ms1

import java.awt.image.BufferedImage
import java.nio.file.{Files, Path}
import javax.imageio.ImageIO
import org.scalatest.funsuite.AnyFunSuite
import scala.collection.JavaConverters._

class MainSpec extends AnyFunSuite {

  private def ecrirePng(chemin: Path): Unit = {
    Files.createDirectories(chemin.getParent)
    ImageIO.write(new BufferedImage(64, 64, BufferedImage.TYPE_INT_RGB), "png", chemin.toFile)
  }

  test("le job écrit une fiche par image valide, puis un _SUCCESS") {
    val racine = Files.createTempDirectory("ms1")
    val raw = racine.resolve("raw")
    val relatif = "train/Tomato___healthy/a.png"
    ecrirePng(raw.resolve(relatif))

    val manifeste = racine.resolve("manifest.csv")
    Files.write(manifeste,
      List(Manifest.Header, Manifest.toLine(Manifest.row(relatif).toOption.get)).asJava)

    val sortie = racine.resolve("out")
    Main.main(Array(manifeste.toString, raw.toString, sortie.toString))

    assert(Files.exists(sortie.resolve("_SUCCESS")))

    val lignes = Files.list(sortie).iterator.asScala
      .filter(_.getFileName.toString.startsWith("part-"))
      .flatMap(p => Files.readAllLines(p).asScala)
      .toList

    assert(lignes.length == 1)
    assert(lignes.head.contains("\"label\":\"saine\""))
  }
}
