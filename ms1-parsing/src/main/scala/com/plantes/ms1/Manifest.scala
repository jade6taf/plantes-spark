package com.plantes.ms1

import com.plantes.contracts.{DomainError, Label, LabelRule}

/** Une ligne du manifeste DB0 : chemin relatif, classe d'origine, label. */
final case class ManifestRow(path: String, sourceClass: String, label: Label)

object Manifest {
  val Header: String = "path,source_class,label"

  /** Construit une ligne à partir du chemin : la classe est le nom du dossier parent. */
  def row(path: String): Either[DomainError, ManifestRow] = {
    val sourceClass = path.split("/").reverse.drop(1).headOption.getOrElse("")
    LabelRule.depuisClasse(sourceClass).map(label => ManifestRow(path, sourceClass, label))
  }

  /** Une ligne CSV. Chaque champ est entre guillemets : une virgule dans un nom ne casse rien. */
  def toLine(row: ManifestRow): String =
    List(row.path, row.sourceClass, texte(row.label)).map(quote).mkString(",")

  /** Relit une ligne produite par toLine. Renvoie le chemin et le label. */
  def parseLine(line: String): Option[(String, Label)] =
    line.stripPrefix("\"").stripSuffix("\"").split("\",\"", -1) match {
      case Array(path, _, labelText) => Label.parse(labelText).toOption.map(label => (path, label))
      case _                         => None
    }

  private def quote(champ: String): String = "\"" + champ.replace("\"", "\"\"") + "\""

  private def texte(label: Label): String = label match {
    case Label.Saine  => "saine"
    case Label.Malade => "malade"
  }
}
