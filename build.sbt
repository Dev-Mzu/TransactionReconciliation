ThisBuild / scalaVersion := "3.8.0"

lazy val root = (project in file("."))
  .settings(
    name := "BankingRecon",
    //libraryDependencies += munit % Test,
    libraryDependencies += "com.github.tototoshi" %% "scala-csv" % "1.3.10"
)

