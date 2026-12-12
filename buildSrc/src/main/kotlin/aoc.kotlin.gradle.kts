plugins {
  kotlin("jvm")
}

repositories {
  mavenCentral()
}

val implementation= configurations.implementation
val libs = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

dependencies {
  implementation(kotlin("stdlib-jdk8"))
  implementation(kotlin("reflect"))
  implementation(libs.findBundle("kotest").get())
}

kotlin {
  compilerOptions {
    freeCompilerArgs.add("-Xfull-value-classes")
  }
}
