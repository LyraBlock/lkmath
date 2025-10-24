package app.lyrablock.lkmath.transformation

import app.lyrablock.lkmath.Vec3d
import app.lyrablock.lkmath.Vec3f
import app.lyrablock.lkmath.transformation.EulerXYZ
import app.lyrablock.lkmath.transformation.Rotation
import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

class AxisAngle(val axis: Vec3f, val angle: Float) : Rotation {
    override fun toMat3x3f(): Mat3x3f {
        val normalizedAxis = axis.normalize()
        val (x, y, z) = normalizedAxis
        val cos = cos(angle)
        val sin = sin(angle)
        val oneMinusCos = 1f - cos

        return Mat3x3d(
            cos + x * x * oneMinusCos, x * y * oneMinusCos - z * sin, x * z * oneMinusCos + y * sin,
            y * x * oneMinusCos + z * sin, cos + y * y * oneMinusCos, y * z * oneMinusCos - x * sin,
            z * x * oneMinusCos - y * sin, z * y * oneMinusCos + x * sin, cos + z * z * oneMinusCos
        ).toMat3x3f()
    }

    override fun toEulerXYZ(): EulerXYZ {
        // Convert axis-angle to quaternion first, then to Euler
        val halfAngle = angle * 0.5f
        val sinHalfAngle = sin(halfAngle)
        val qw = cos(halfAngle)
        val qx = axis.x * sinHalfAngle
        val qy = axis.y * sinHalfAngle
        val qz = axis.z * sinHalfAngle

        // Convert quaternion to Euler XYZ
        val sinr_cosp = 2f * (qw * qx + qy * qz)
        val cosr_cosp = 1f - 2f * (qx * qx + qy * qy)
        val roll = atan2(sinr_cosp, cosr_cosp)

        var sinp = 2f * (qw * qy - qz * qx)
        if (sinp > 1f) sinp = 1f
        if (sinp < -1f) sinp = -1f
        val pitch = asin(sinp)

        val siny_cosp = 2f * (qw * qz + qx * qy)
        val cosy_cosp = 1f - 2f * (qy * qy + qz * qz)
        val yaw = atan2(siny_cosp, cosy_cosp)

        return EulerXYZ(roll.toDouble(), pitch.toDouble(), yaw.toDouble())
    }

    override fun toAxisAngle(): AxisAngle = this
    override fun transform(vec: Vec3f): Vec3f {
        val matrix = toMat3x3f()
        return matrix * vec
    }

    override fun transform(vec: Vec3d): Vec3d {
        val matrix = toMat3x3f().toMat3x3d()
        return matrix * vec
    }

    override fun transform(vecs: List<Vec3f>): List<Vec3f> = vecs.map { transform(it) }

    override fun transform(vecs: List<Vec3d>): List<Vec3d> = vecs.map { transform(it) }
}