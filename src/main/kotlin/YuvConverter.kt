package org.ssoft

import java.nio.ByteBuffer

// Native functions are declared as 'external'
object YuvConverter {
    // Load the shared library containing your JNI C/C++ code
    init {
        NativeLoader.load("yuvconverter")
    }

    external fun convertNV12toARGB(
        nv12Buffer: ByteBuffer, // Direct buffer
        argbPtr: Long,
        width: Int,
        height: Int
    ): Int


    external fun convertA420toARGB(
        a420Buffer: ByteBuffer, // Direct buffer
        argbPtr: Long,
        width: Int,
        height: Int
    ): Int


}