import java.util.Properties
import kotlin.apply

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.dokka)
    id("maven-publish")
    `java-library`
}


group = libs.me.yuv.converter.get().group
version = libs.versions.me.yuv.converter.get()

kotlin {
    jvmToolchain(17)
}

// Task to run Doxygen
tasks.register("doxygen", Exec::class) {
    commandLine("doxygen", "Doxyfile")
}

// Task to create a JAR with the Doxygen documentation
val doxygenJar by tasks.registering(Jar::class) {
    dependsOn("doxygen")
    from("build/doxygen/html")
    archiveClassifier.set("doxygen")
}

// Task to create a JAR with the Dokka documentation
val javadocJar by tasks.registering(Jar::class) {
    val dokkaTask = tasks.named("dokkaGenerateHtml")
    dependsOn(dokkaTask)
    from(dokkaTask.map { it.outputs })
    archiveClassifier.set("javadoc")
}


publishing {
    val rName = propertiesLocal["repsy.name"]
    val rKey = propertiesLocal["repsy.key"]
    repositories {
        mavenLocal()
        maven {
            name = "tmpRepo"
            url = uri("/tmp/___/repo")
        }
        maven {
            name = "repsy.io"
            url = uri("https://repo.repsy.io/mvn/${rName}/public")
            credentials {
                username = rName
                password = rKey
            }
        }
    }
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            artifact(javadocJar)
            artifact(doxygenJar)
        }
    }
}


val Project.propertiesLocal: LocalProperties get() = LocalProperties.get(this)

class LocalProperties private constructor(private val project: Project) {
    val prop = Properties().apply {
        project.rootProject.file("local.properties").reader().use {
            load(it)
        }
    }

    companion object {
        private lateinit var instance: LocalProperties
        internal fun get(project: Project): LocalProperties {
            if (!::instance.isInitialized) {
                instance = LocalProperties(project)
            }
            return instance
        }
    }

    operator fun get(key: String): String? = prop[key] as? String
}