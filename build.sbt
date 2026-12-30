// Version utiliser pour ce projet

ThisBuild / scalaVersion := "2.12.18"

lazy val common = (project in file("common"))
  .settings(
    libraryDependencies ++= Seq(
      "org.scalatest" %% "scalatest" % "3.2.18" % Test,
      "io.circe" %% "circe-core"    % "0.14.6",
      "io.circe" %% "circe-generic" % "0.14.6",
      "io.circe" %% "circe-parser"  % "0.14.6"
    )
  )

// MS1 : parsing des images et écriture de Storage 1
lazy val ms1Parsing = (project in file("ms1-parsing"))
  .dependsOn(common)
  .settings(
    libraryDependencies ++= Seq(
      "org.apache.spark" %% "spark-core" % "3.5.1",
      "org.scalatest"    %% "scalatest"  % "3.2.18" % Test
    ),
    // Spark sur Java 17 a besoin de ces ouvertures de modules, sinon erreurs IllegalAccessError
    run / fork := true,
    Test / fork := true,
    run / javaOptions ++= sparkJavaOptions,
    Test / javaOptions ++= sparkJavaOptions
  )

lazy val sparkJavaOptions = Seq(
  "--add-opens=java.base/java.lang=ALL-UNNAMED",
  "--add-opens=java.base/java.lang.invoke=ALL-UNNAMED",
  "--add-opens=java.base/java.nio=ALL-UNNAMED",
  "--add-opens=java.base/java.util=ALL-UNNAMED",
  "--add-opens=java.base/sun.nio.ch=ALL-UNNAMED"
)
