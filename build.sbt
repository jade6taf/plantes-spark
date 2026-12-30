// Version utiliser pour ce projet

ThisBuild / scalaVersion := "2.12.18"

lazy val common = (project in file("common"))
  .settings(
    libraryDependencies ++= Seq(
      // Les tests
      "org.scalatest" %% "scalatest" % "3.2.18" % Test,
      // La bibliothèque qui traduit les fiches en JSON et inversement
      "io.circe" %% "circe-core"    % "0.14.6",
      "io.circe" %% "circe-generic" % "0.14.6",
      "io.circe" %% "circe-parser"  % "0.14.6"
    )
  )