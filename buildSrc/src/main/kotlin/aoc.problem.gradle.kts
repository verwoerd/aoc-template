import gradle.kotlin.dsl.accessors._208ce83d4161e7c90ce1b1ed826bef34.implementation

plugins {
  id("aoc.kotlin")
  application
}

val year: String = project.property("year") as String
val day : String = project.name.takeLast(2).dropWhile { it == '0' }
val session: String = extra["aoc.session"]?.toString() ?: ""

val implementation= configurations.implementation
val libs = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

dependencies {
  implementation(project(":shared"))
  implementation(libs.findLibrary("coroutines").get())
}

tasks {
  withType<Test>() {
    useJUnitPlatform()
  }
  withType<JavaExec>() {
    environment("AOC_YEAR" to year,"AOC_DAY" to day, "AOC_SESSION" to session )
  }
}
