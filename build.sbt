// Version utiliser pour ce projet

ThisBuild / scalaVersion := "2.12.18"

lazy val common = (project in file("common"))
  .settings(
    libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.18" % Test
  )