cmake_minimum_required(VERSION 3.10)
project(YuvConverter)

# Find PkgConfig
find_package(PkgConfig REQUIRED)

# Find JNI (Java Native Interface)
# This is required to build the bridge between Kotlin/Java and C++
find_package(JNI REQUIRED)
if (NOT JNI_INCLUDE_DIRS)
    message(FATAL_ERROR "Could not find JNI include directories. Make sure a JDK is installed and JAVA_HOME is set.")
endif()

# Find the libyuv library
# libyuv is used for the high-performance color conversion
find_path(LIBYUV_INCLUDE_DIR NAMES libyuv.h)
find_library(LIBYUV_LIBRARY NAMES yuv)

if (NOT LIBYUV_INCLUDE_DIR OR NOT LIBYUV_LIBRARY)
    message(FATAL_ERROR "libyuv development files (libyuv-dev) not found. Please install them (e.g., 'sudo apt-get install libyuv-dev').")
endif()


# Add the include directories for JNI, libyuv
include_directories(${JNI_INCLUDE_DIRS} ${LIBYUV_INCLUDE_DIR})

# Add the source file and create the shared library
add_library(yuvconverter SHARED src/main/jni/YuvConverter.cpp)

# Link the yuvconverter library against libyuv
target_link_libraries(yuvconverter ${LIBYUV_LIBRARY} )

# Set properties for the output file to ensure the name is 'libyuvconverter.so'
set_target_properties(yuvconverter PROPERTIES
    PREFIX "lib"
    OUTPUT_NAME "yuvconverter"
)
