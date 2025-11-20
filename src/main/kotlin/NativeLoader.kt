package org.ssoft

import kotlin.io.path.createTempFile

internal object NativeLoader {
    private val loaded = mutableSetOf<String>()

    val osArch by lazy {
        System.getProperty("os.arch").lowercase()
    }

    val arm64 by lazy {
        osArch.contains("aarch64") || osArch.contains("arm64")
    }

    val amd64 by lazy {
        osArch.contains("amd64") || osArch.contains("x86_64")
    }

    fun load(name: String) {
        if (loaded.contains(name)) return

        // Get the JVM architecture property
        val osArch = System.getProperty("os.arch").lowercase()

        val libFolder: String = when {
            amd64 -> "linux-amd64"
            arm64 -> "linux-arm64"
            else -> throw UnsupportedOperationException("Unsupported Linux architecture: $osArch")
        }

        val libName = "lib$name.so"
        val resourcePath = "/native/$libFolder/$libName"

        try {
            // 1. Get the shared library resource from the JAR
            val inputStream = NativeLoader::class.java.getResourceAsStream(resourcePath)
                ?: throw UnsatisfiedLinkError("Native library not found in JAR at $resourcePath")

            // 2. Extract the resource to a temporary file
            val tempFile = createTempFile(libName).toFile()
            tempFile.deleteOnExit() // JVM deletes it on exit

            inputStream.use { input ->
                tempFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            }

            // 3. Load the library from the temporary absolute path
            System.load(tempFile.absolutePath)
            loaded.add(name)
        } catch (e: Exception) {
            // Log and throw if loading fails (e.g., file not found, permission denied, JNI error)
            throw UnsatisfiedLinkError("Failed to load native library ($libFolder): ${e.message}")
        }
    }
}