ThisBuild / scalaVersion := "2.12.18"
ThisBuild / organization := "com.plantes"
ThisBuild / version      := "0.1.0"

val sparkVersion = "3.5.1"

lazy val root = (project in file("."))
  .aggregate(common, integration)
  .settings(name := "plantes-spark", publish / skip := true)

// Module partagé : contrats de données, erreurs, spécification des features.
lazy val common = (project in file("common"))
  .settings(
    name := "common",
    libraryDependencies ++= Seq(
      "io.circe" %% "circe-core"    % "0.14.6",
      "io.circe" %% "circe-generic" % "0.14.6",
      "io.circe" %% "circe-parser"  % "0.14.6",
      "org.scalatest" %% "scalatest" % "3.2.18" % Test
    )
  )

// Tests bout en bout (P1). Dépend de common et des jobs Spark une fois mergés.
lazy val integration = (project in file("tests/integration"))
  .dependsOn(common)
  .settings(
    name := "integration",
    publish / skip := true,
    Test / fork := true,
    libraryDependencies ++= Seq(
      "org.apache.spark" %% "spark-core" % sparkVersion % Test,
      "org.apache.spark" %% "spark-sql"  % sparkVersion % Test,
      "org.scalatest"    %% "scalatest"  % "3.2.18"     % Test
    )
  )

// À ajouter par P2, P3, P4 au fur et à mesure de leurs merges :
//   lazy val ms1Parsing    = (project in file("ms1-parsing")).dependsOn(common)
//   lazy val ms2Scoring    = (project in file("ms2-scoring")).dependsOn(common)
//   lazy val ms3Prediction = (project in file("ms3-prediction")).dependsOn(common)
