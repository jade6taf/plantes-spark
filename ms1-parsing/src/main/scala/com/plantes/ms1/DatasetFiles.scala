package com.plantes.ms1

import java.nio.file.{Files, Path}
import scala.collection.JavaConverters._

/** Liste les images d'un dossier, en chemins relatifs et triés. */
object DatasetFiles {
  private val extensions: List[String] = List(".jpg", ".jpeg", ".png")

  def list(root: Path): List[String] = {
    val flux = Files.walk(root)
    try {
      flux.iterator.asScala
        .filter(p => Files.isRegularFile(p) && estImage(p))
        .map(p => root.relativize(p).toString.replace('\\', '/'))
        .toList
        .sorted
    } finally flux.close()
  }

  private def estImage(p: Path): Boolean = {
    val nom = p.getFileName.toString.toLowerCase
    extensions.exists(ext => nom.endsWith(ext))
  }
}
