package com.plantes.ms1

import java.nio.file.{Files, Path}
import org.scalatest.funsuite.AnyFunSuite

class DatasetFilesSpec extends AnyFunSuite {

  private def creerFichier(racine: Path, relatif: String): Unit = {
    val f = racine.resolve(relatif)
    Files.createDirectories(f.getParent)
    Files.createFile(f)
  }

  test("ne liste que les images, en chemins relatifs triés") {
    val racine = Files.createTempDirectory("dataset")
    creerFichier(racine, "train/Tomato___healthy/b.JPG")
    creerFichier(racine, "train/Tomato___healthy/a.JPG")
    creerFichier(racine, "train/Tomato___healthy/.DS_Store")

    assert(DatasetFiles.list(racine) ==
      List("train/Tomato___healthy/a.JPG", "train/Tomato___healthy/b.JPG"))
  }
}
