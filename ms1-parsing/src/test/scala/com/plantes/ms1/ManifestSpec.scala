package com.plantes.ms1

import com.plantes.contracts.Label
import org.scalatest.funsuite.AnyFunSuite

class ManifestSpec extends AnyFunSuite {

  test("une feuille healthy devient saine") {
    assert(Manifest.row("train/Tomato___healthy/a.JPG").map(_.label) == Right(Label.Saine))
  }

  test("une classe avec virgule reste malade et garde son nom") {
    val r = Manifest.row("train/Pepper,_bell___Bacterial_spot/b.JPG")
    assert(r.map(_.sourceClass) == Right("Pepper,_bell___Bacterial_spot"))
    assert(r.map(_.label) == Right(Label.Malade))
  }

  test("un fichier sans dossier parent renvoie une erreur") {
    assert(Manifest.row("a.JPG").isLeft)
  }

  test("une ligne CSV peut être relue") {
    val r = Manifest.row("train/Pepper,_bell___healthy/c.JPG").toOption.get
    assert(Manifest.parseLine(Manifest.toLine(r)) == Some((r.path, Label.Saine)))
  }
}
