package com.plantes.contracts

object LabelRule {
  // Une classe contenant "healthy" est saine, les autres sont malades
  def depuisClasse(classe: String): Either[DomainError, Label] =
    classe.toLowerCase match {
      case c if c.contains("healthy") => Right(Label.Saine)
      case c if c.isEmpty             => Left(DomainError.InvalidLabel(classe))
      case _                          => Right(Label.Malade)
    }
}