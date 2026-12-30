package com.plantes.contracts

import io.circe.parser.decode
import io.circe.syntax._
import org.scalatest.funsuite.AnyFunSuite
import Codecs._

class CodecsSpec extends AnyFunSuite {

  // Test "aller-retour" : on transforme la fiche en texte, puis on la relit.
  // On doit retrouver exactement la même fiche.
  test("ParsedImage fait l'aller-retour JSON") {
    val fiche = ParsedImage("abc", "train/x.JPG", Label.Malade, 256, 256, 3)
    assert(decode[ParsedImage](fiche.asJson.noSpaces) == Right(fiche))
  }

  test("ScoredImage fait l'aller-retour JSON") {
    val fiche = ScoredImage("abc", Label.Saine, Vector.fill(16)(0.5))
    assert(decode[ScoredImage](fiche.asJson.noSpaces) == Right(fiche))
  }

  test("FeatureSpec contient 16 noms") {
    assert(FeatureSpec.names.length == 16)
  }

  test("un JSON invalide renvoie une erreur") {
    assert(decode[ParsedImage]("{pas du json").isLeft)
  }
}