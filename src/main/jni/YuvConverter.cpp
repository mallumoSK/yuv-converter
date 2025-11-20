#include <jni.h>
#include <cstdint>
#include "libyuv.h"

// --- Start of Java_org_ssoft_YuvConverter_convertA420toARGB ---
/**
 * This function converts a standard A420 frame to ARGB, writing to an externally provided pointer.
 * A420 is a planar YUV format with a full-resolution alpha plane.
 * This function assumes the input buffer contains contiguous Y, U, V, and A planes.
 * The caller is responsible for managing the memory pointed to by argbPtr.
 */
extern "C" JNIEXPORT jint JNICALL
Java_org_ssoft_YuvConverter_convertA420toARGB(
    JNIEnv *env,
    jobject /* this */,
    jobject a420Buffer,    // Input: A420 buffer (as a direct buffer)
    jlong argbPtr,         // External pointer to ARGB buffer
    jint width,
    jint height) {

    // Get a direct pointer to the A420 data.
    auto *a420_data = static_cast<uint8_t *>(env->GetDirectBufferAddress(a420Buffer));
    if (a420_data == nullptr) {
        return -1; // Could not get direct buffer address
    }

    uint8_t* argb_data = reinterpret_cast<uint8_t*>(argbPtr);
    if (argb_data == nullptr) {
        return -2; // Invalid external pointer
    }

    // Define strides for the source A420 planes.
    const int y_stride = width;
    const int u_stride = (width + 1) / 2;
    const int v_stride = u_stride;
    const int a_stride = width;

    // Calculate the starting pointers for each plane based on a contiguous layout.
    const int y_plane_size = y_stride * height;
    const int u_plane_size = u_stride * ((height + 1) / 2);
    const int v_plane_size = v_stride * ((height + 1) / 2);

    const uint8_t *y_plane = a420_data;
    const uint8_t *u_plane = y_plane + y_plane_size;
    const uint8_t *v_plane = u_plane + u_plane_size;
    const uint8_t *a_plane = v_plane + v_plane_size;

    // Define the destination stride for the BGRA buffer.
    const int dst_stride_bgra = width * 4;

    // Use libyuv's I420AlphaToARGB function for conversion.
    // On little-endian systems (like x86), ARGB is equivalent to BGRA in memory.
    int result = libyuv::I420AlphaToARGB(
        y_plane, y_stride,
        u_plane, u_stride,
        v_plane, v_stride,
        a_plane, a_stride,
        argb_data, dst_stride_bgra,
        width, height,
        0 // attenuate: 0 = false (no premultiplication), 1 = true.
    );

    return result;
}
// --- End of Java_org_ssoft_YuvConverter_convertA420aToBGRApointerExternal ---


// --- Start of Java_org_ssoft_YuvConverter_convertNV12toARGB ---
/**
 * This function converts an NV12 buffer to ARGB, writing to an externally provided pointer.
 * The caller is responsible for managing the memory pointed to by argbPtr.
 */
extern "C" JNIEXPORT jint JNICALL
Java_org_ssoft_YuvConverter_convertNV12toARGB(
    JNIEnv *env,
    jobject /* this */,
    jobject nv12Buffer,    // Input: NV12 buffer
    jlong argbPtr,         // External pointer to ARGB buffer
    jint width,
    jint height) {

    // Get a direct pointer to the NV12 data.
    auto *nv12_data = static_cast<uint8_t *>(env->GetDirectBufferAddress(nv12Buffer));
    if (nv12_data == nullptr) {
        return -1;
    }

    // Cast the jlong pointer to a uint8_t*
    uint8_t* argb_data = reinterpret_cast<uint8_t*>(argbPtr);
    if (argb_data == nullptr) {
        return -2; // Invalid external pointer
    }

    // Define the layout for the NV12 frame.
    const int y_stride = width;
    const int uv_stride = width; // For NV12, UV are interleaved in one plane.

    const uint8_t *y_plane = nv12_data;
    const uint8_t *uv_plane = y_plane + (width * height);

    // The destination stride for BGRA is width * 4 bytes per pixel.
    const int dst_stride_bgra = width * 4;

    // Use the NV12ToARGB conversion function. Note: libyuv's ARGB is typically BGRA on little-endian systems.
    int result = libyuv::NV12ToARGB(
        y_plane, y_stride,
        uv_plane, uv_stride,
        argb_data, dst_stride_bgra,
        width, height
    );

    return result;
}
// --- End of Java_org_ssoft_YuvConverter_convertNV12ToBGRApointerExternal ---