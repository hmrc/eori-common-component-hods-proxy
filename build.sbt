import sbt.Keys.*
import sbt.*
import uk.gov.hmrc.DefaultBuildSettings
import uk.gov.hmrc.DefaultBuildSettings.{addTestReportOption, defaultSettings, scalaSettings, targetJvm}

import scala.language.postfixOps
name := "eori-common-component-hods-proxy"
ThisBuild / majorVersion := 0
PlayKeys.devSettings := Seq("play.server.http.port" -> "6753")
ThisBuild / scalaVersion := "3.9.0"

lazy val commonSettings: Seq[Setting[?]] = defaultSettings()

lazy val microservice = (project in file("."))
  .enablePlugins(play.sbt.PlayScala, SbtDistributablesPlugin)
  .disablePlugins(sbt.plugins.JUnitXmlReportPlugin)
  .settings(commonSettings, scoverageSettings)
  .settings(
    libraryDependencies ++= AppDependencies.compile ++ AppDependencies.test,
    dependencyOverrides ++= AppDependencies.overrides,
    scoverageSettings,

    // Override sbt-auto-build's default JVM target (Java 11) to match our Java 21 runtime.
    uk.gov.hmrc.DefaultBuildSettings.targetJvm := "jvm-21",
  )

lazy val unitTestSettings =
  inConfig(Test)(Defaults.testTasks) ++
    Seq(
      Test / unmanagedSourceDirectories := Seq((Test / baseDirectory).value / "test"),
      addTestReportOption(Test, "test-reports")
    )

lazy val scoverageSettings: Seq[Setting[?]] = Seq(
  coverageExcludedPackages := List(
    "<empty>"
    , "Reverse.*"
    , ".*(BuildInfo|Routes).*"
    , ".*Logger.*"
  ).mkString(";"),
  coverageMinimumStmtTotal := 94,
  coverageFailOnMinimum := true,
  coverageHighlighting := true,
  Test / parallelExecution := false
)
scalastyleConfig := baseDirectory.value / "project" / "scalastyle-config.xml"

scalacOptions ++= Seq (
  "-Wconf:src=routes/.*:s",
  "-Wconf:msg=Flag.*repeatedly:s"
)

val it = project
  .enablePlugins(PlayScala)
  .dependsOn(microservice % "test->test") // the "test->test" allows reusing test code and test dependencies
  .settings(DefaultBuildSettings.itSettings())
  .settings(libraryDependencies ++= AppDependencies.test)
  .settings(
    // Override sbt-auto-build's default JVM target (Java 11) to match our Java 21 runtime.
    uk.gov.hmrc.DefaultBuildSettings.targetJvm := "jvm-21",
  )
