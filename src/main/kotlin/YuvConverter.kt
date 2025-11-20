package org.ssoft

import java.nio.ByteBuffer

/**
 * A native library wrapper for YUV to ARGB color conversion.
 * This object provides high-performance conversion routines implemented in C++ with libyuv.
 */
object YuvConverter {
    init {
        NativeLoader.load("yuvconverter")
    }

    /**
     * Converts an NV12 buffer to ARGB format.
     *
     * @param nv12Buffer A direct ByteBuffer containing the NV12 frame data.
     * @param argbPtr A pointer to the destination ARGB buffer.
     * @param width The width of the frame.
     * @param height The height of the frame.
     * @return 0 on success, or a non-zero error code on failure.
     */
    external fun convertNV12toARGB(
        nv12Buffer: ByteBuffer,
        argbPtr: Long,
        width: Int,
        height: Int
    ): Int

    /**
     * Converts an A420 buffer to ARGB format.
     *
     * @param a420Buffer A direct ByteBuffer containing the A420 frame data.
     * @param argbPtr A pointer to the destination ARGB buffer.
     * @param width The width of the frame.
     * @param height The height of the frame.
     * @return 0 on success, or a non-zero error code on failure.
     */
    external fun convertA420toARGB(
        a420Buffer: ByteBuffer,
        argbPtr: Long,
        width: Int,
        height: Int
    ): Int
}