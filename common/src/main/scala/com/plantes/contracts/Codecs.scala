package com.plantes.contracts

import io.circe.{Decoder, Encoder}
import io.circe.generic.semiauto.{deriveDecoder, deriveEncoder}

// Codecs : les "traducteurs" entre une fiche Scala et du JSON.
// "Encoder" : fiche vers JSON. "Decoder" : JSON vers fiche.
object Codecs {

  // Label s'écrit comme du texte : "saine" ou "malade"
  implicit val labelEncoder: Encoder[Label] = Encoder.encodeString.contramap {
    case Label.Saine  => "saine"
    case Label.Malade => "malade"
  }

  implicit val labelDecoder: Decoder[Label] = Decoder.decodeString.emap {
    case "saine"  => Right(Label.Saine)
    case "malade" => Right(Label.Malade)
    case autre    => Left(s"Label inconnu : $autre")
  }

  // Pour les deux fiches, circe construit automatiquement le traducteur
  // à partir des champs de la case class.
  implicit val parsedImageEncoder: Encoder[ParsedImage] = deriveEncoder
  implicit val parsedImageDecoder: Decoder[ParsedImage] = deriveDecoder

  implicit val scoredImageEncoder: Encoder[ScoredImage] = deriveEncoder
  implicit val scoredImageDecoder: Decoder[ScoredImage] = deriveDecoder
}