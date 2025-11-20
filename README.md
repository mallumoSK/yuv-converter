# YUV Converter

[![repsy.io](https://img.shields.io/maven-metadata/v?label=repsy.io&metadataUrl=https://repo.repsy.io/mvn/mallumo/public/org/ssoft/yuv-converter/maven-metadata.xml)](https://repo.repsy.io/mvn/mallumo/public/org/ssoft/yuv-converter)

A high-performance library for converting YUV image formats to ARGB, accelerated with libyuv and exposed to Kotlin via JNI.

## Features

*   Converts NV12 to ARGB.
*   Converts A420 to ARGB.
*   Cross-platform builds using Docker.
*   Publishes as a Maven artifact with sources and documentation.

## Requirements

*   Docker
*   Gradle
*   Java 17+

## Building the Project

The project is built in three stages:

1.  **Build Docker Images**: This script builds the Docker images for both `amd64` and `arm64` architectures.
    ```bash
    ./docker/build-docker.sh
    ```

2.  **Compile Native Code**: This script compiles the C++ code inside the Docker containers.
    ```bash
    ./docker/compile.sh
    ```

3.  **Build the Kotlin Library**: This will build the Kotlin part of the library.
    ```bash
    ./gradlew build
    ```

## Usage

Add the library as a dependency to your `build.gradle.kts`:

```kotlin
dependencies {
    implementation("me.yuv.converter:yuv-converter:VERSION")
}
```

Then, in your Kotlin code, you can use the `YuvConverter` object:

```kotlin
import org.ssoft.YuvConverter
import java.nio.ByteBuffer

// Allocate a direct ByteBuffer for the NV12 data
val nv12Data: ByteBuffer = ...
val argbPointer: Long = ... // Pointer to the destination ARGB buffer
val width = 1920
val height = 1080

// Convert the frame
val result = YuvConverter.convertNV12toARGB(nv12Data, argbPointer, width, height)

if (result == 0) {
    println("Conversion successful!")
}
```

## Publishing to Maven Local

To build the library and publish it to your local Maven repository (`~/.m2/repository`), run the following command:

```bash
./gradlew publishToMavenLocal
```

This command will automatically trigger the following tasks:

*   `doxygen`: Generates documentation from the C++ source code.
*   `doxygenJar`: Packages the Doxygen documentation into a JAR.
*   `dokkaGenerateHtml`: Generates documentation from the Kotlin source code.
*   `javadocJar`: Packages the Dokka documentation into a JAR.
*   `jar`: Compiles and packages the Kotlin code into a JAR.
*   `sourcesJar`: Packages the Kotlin source code into a JAR.
*   `publishMavenPublicationToMavenLocal`: Publishes all the generated artifacts to your local Maven repository.
