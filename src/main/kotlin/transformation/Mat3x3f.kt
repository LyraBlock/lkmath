package app.lyrablock.lkmath.transformation

import app.lyrablock.lkmath.Vec3f
import kotlin.math.*

data class Mat3x3f(
    val m00: Float, val m01: Float, val m02: Float,
    val m10: Float, val m11: Float, val m12: Float,
    val m20: Float, val m21: Float, val m22: Float
) {
    
    operator fun get(row: Int, col: Int): Float = when (row * 3 + col) {
        0 -> m00; 1 -> m01; 2 -> m02
        3 -> m10; 4 -> m11; 5 -> m12
        6 -> m20; 7 -> m21; 8 -> m22
        else -> throw IndexOutOfBoundsException("Matrix indices must be 0-2, got [$row, $col]")
    }
    
    operator fun times(other: Vec3f): Vec3f {
        return Vec3f(
            m00 * other.x + m01 * other.y + m02 * other.z,
            m10 * other.x + m11 * other.y + m12 * other.z,
            m20 * other.x + m21 * other.y + m22 * other.z
        )
    }
    
    operator fun times(other: Mat3x3f): Mat3x3f {
        return Mat3x3f(
            m00 * other.m00 + m01 * other.m10 + m02 * other.m20,
            m00 * other.m01 + m01 * other.m11 + m02 * other.m21,
            m00 * other.m02 + m01 * other.m12 + m02 * other.m22,
            m10 * other.m00 + m11 * other.m10 + m12 * other.m20,
            m10 * other.m01 + m11 * other.m11 + m12 * other.m21,
            m10 * other.m02 + m11 * other.m12 + m12 * other.m22,
            m20 * other.m00 + m21 * other.m10 + m22 * other.m20,
            m20 * other.m01 + m21 * other.m11 + m22 * other.m21,
            m20 * other.m02 + m21 * other.m12 + m22 * other.m22
        )
    }
    
    fun transpose(): Mat3x3f {
        return Mat3x3f(
            m00, m10, m20,
            m01, m11, m21,
            m02, m12, m22
        )
    }
    
    fun det(): Float {
        return m00 * (m11 * m22 - m12 * m21) -
               m01 * (m10 * m22 - m12 * m20) +
               m02 * (m10 * m21 - m11 * m20)
    }
    

    fun inverse(): Mat3x3f {
        val det = det()
        if (abs(det) < 1e-6f) {
            throw ArithmeticException("Matrix is not invertible (determinant is zero)")
        }
        
        val invDet = 1f / det
        
        return Mat3x3f(
            invDet * (m11 * m22 - m12 * m21),
            invDet * (m02 * m21 - m01 * m22),
            invDet * (m01 * m12 - m02 * m11),
            invDet * (m12 * m20 - m10 * m22),
            invDet * (m00 * m22 - m02 * m20),
            invDet * (m02 * m10 - m00 * m12),
            invDet * (m10 * m21 - m11 * m20),
            invDet * (m01 * m20 - m00 * m21),
            invDet * (m00 * m11 - m01 * m10)
        )
    }
    
    fun toMat3x3d(): Mat3x3d {
        return Mat3x3d(
            m00.toDouble(), m01.toDouble(), m02.toDouble(),
            m10.toDouble(), m11.toDouble(), m12.toDouble(),
            m20.toDouble(), m21.toDouble(), m22.toDouble()
        )
    }
    
    companion object {
        val IDENTITY = Mat3x3f(
            1f, 0f, 0f,
            0f, 1f, 0f,
            0f, 0f, 1f
        )
    }
}