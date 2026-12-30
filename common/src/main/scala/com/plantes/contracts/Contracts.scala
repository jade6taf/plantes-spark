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

// ParsedImage : la fiche d'identité d'une photo de feuille.
// MS1 écrit une fiche par image valide, dans Storage 1.
// "final case class" : une boîte qui range plusieurs informations ensemble.
final case class ParsedImage(

  // L'identifiant de l'image.
  // C'est une empreinte (SHA-256) du chemin : une sorte d'empreinte digitale.
  // Deux chemins différents donnent deux empreintes différentes.
  // Grâce à elle, on retrouve la même image dans les autres fichiers.
  id: String,

  // Le chemin de l'image, à partir du dossier data/raw.
  // Exemple : "train/Tomato___healthy/img_0001.JPG"
  path: String,

  // La classe de la feuille : Saine ou Malade.
  // On utilise le type Label qu'on a écrit plus haut, pour ne pas se tromper.
  label: Label,

  // La largeur de l'image, en pixels.
  width: Int,

  // La hauteur de l'image, en pixels.
  height: Int,

  // Le nombre de canaux de couleur.
  // 3 pour les couleurs classiques (Rouge, Vert, Bleu).
  channels: Int
)

// ScoredImage : les nombres calculés pour une image.
// MS2 écrit une fiche par image, dans Storage 2.
// Ce sont ces nombres (les "features") que le modèle apprendra à lire.
final case class ScoredImage(

  // Le même identifiant que dans ParsedImage.
  // C'est lui qui permet de relier les deux fiches.
  id: String,

  // La vraie classe de la feuille : Saine ou Malade.
  // Le modèle en a besoin pendant l'entraînement, pour savoir s'il a raison.
  label: Label,

  // La liste des nombres calculés à partir de l'image.
  // Vector : une liste ordonnée. Double : un nombre à virgule.
  // L'ordre est très important : le 1er nombre doit toujours être
  // la même mesure, pour l'entraînement comme pour la prédiction.
  // Cet ordre est défini dans FeatureSpec.names (16 valeurs).
  features: Vector[Double]
)