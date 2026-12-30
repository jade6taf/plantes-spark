package com.plantes.contracts

sealed trait DomainError

object DomainError {
  final case class InvalidLabel(raw: String) extends DomainError
}

sealed trait Label

object Label {
  case object Saine  extends Label
  case object Malade extends Label
}