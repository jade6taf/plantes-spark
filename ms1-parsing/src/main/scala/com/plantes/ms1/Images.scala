package com.plantes.ms1

import java.io.InputStream
import javax.imageio.ImageIO

/** Vérifie qu'une image est lisible et de taille correcte. */
object Images {
  val TailleMinimale: Int = 32

  /** Renvoie (largeur, hauteur, canaux) ou la raison du rejet. Ferme le flux dans tous les cas. */
  def decoder(in: InputStream): Either[String, (Int, Int, Int)] =
    try {
      Option(ImageIO.read(in)) match {
        case None => Left("format d'image non reconnu")
        case Some(img) if img.getWidth < TailleMinimale || img.getHeight < TailleMinimale =>
          Left(s"image trop petite : ${img.getWidth}x${img.getHeight}")
        case Some(img) =>
          Right((img.getWidth, img.getHeight, img.getRaster.getNumBands))
      }
    } catch {
      case e: Exception => Left(s"lecture impossible : ${e.getMessage}")
    } finally in.close()
}
