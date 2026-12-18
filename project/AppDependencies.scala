import play.core.PlayVersion
import sbt._

object AppDependencies {

  val bootstrapVersion = "10.10.0"

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"              %% "bootstrap-backend-play-30"      % bootstrapVersion,
    "uk.gov.hmrc"              %% "internal-auth-client-play-30"   % "4.4.0"
  )

  val overrides: Seq[ModuleID] = Seq(
    "at.yawk.lz4"               %  "lz4-java"                      % "1.16.0",
    "ch.qos.logback"            % "logback-core"                   % "1.6.8",
    "org.apache.commons"        % "commons-lang3"                  % "3.22.0"
  )

  val test: Seq[ModuleID] = Seq(
    "org.scalatest"            %% "scalatest"                      % "3.2.20"             % Test,
    "org.playframework"        %% "play-test"                      % PlayVersion.current  % Test,
    "org.scalatestplus.play"   %% "scalatestplus-play"             % "7.0.2"              % Test,
    "org.mockito"              %  "mockito-core"                   % "5.25.0"             % Test,
    "uk.gov.hmrc"              %% "bootstrap-test-play-30"         % bootstrapVersion     % Test
  )
}
