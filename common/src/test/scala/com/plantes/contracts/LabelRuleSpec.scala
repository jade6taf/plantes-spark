package com.plantes.contracts

import org.scalatest.funsuite.AnyFunSuite

class LabelRuleSpec extends AnyFunSuite {

  test("Tomato___healthy est saine") {
    assert(LabelRule.depuisClasse("Tomato___healthy") == Right(Label.Saine))
  }

  test("Pepper,_bell___Bacterial_spot est malade") {
    assert(LabelRule.depuisClasse("Pepper,_bell___Bacterial_spot") == Right(Label.Malade))
  }

  test("Corn_(maize)___Common_rust_ est malade") {
    assert(LabelRule.depuisClasse("Corn_(maize)___Common_rust_") == Right(Label.Malade))
  }

  test("un nom vide renvoie une erreur") {
    assert(LabelRule.depuisClasse("").isLeft)
  }
}