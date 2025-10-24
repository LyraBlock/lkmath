package app.lyrablock.lkmath.transformation

import app.lyrablock.lkmath.Vec3d
import app.lyrablock.lkmath.Vec3f
import app.lyrablock.lkmath.transformation.Rotation
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

data class EulerXYZ(val x: Double, val y: Double, val z: Double): Rotation {
    override fun toMat3x3f(): Mat3x3f {
        val cx = cos(x).toFloat()
        val sx = sin(x).toFloat()
        val cy = cos(y).toFloat()
        val sy = sin(y).toFloat()
        val cz = cos(z).toFloat()
        val sz = sin(z).toFloat()

        return Mat3x3f(
            cy * cz, sx * sy * cz - cx * sz, cx * sy * cz + sx * sz,
            cy * sz, sx * sy * sz + cx * cz, cx * sy * sz - sx * cz,
            -sy,     sx * cy,                cx * cy
        )
    }

    override fun toEulerXYZ(): EulerXYZ = this

    override fun toAxisAngle(): AxisAngle {
        // Convert Euler XYZ to quaternion first, then to axis-angle
        val (roll, pitch, yaw) = this
        val cr = cos(roll * 0.5)
        val sr = sin(roll * 0.5)
        val cp = cos(pitch * 0.5)
        val sp = sin(pitch * 0.5)
        val cy = cos(yaw * 0.5)
        val sy = sin(yaw * 0.5)

        val qw = cr * cp * cy + sr * sp * sy
        val qx = sr * cp * cy - cr * sp * sy
        val qy = cr * sp * cy + sr * cp * sy
        val qz = cr * cp * sy - sr * sp * cy

        val length = sqrt(qx * qx + qy * qy + qz * qz)
        if (length < 1e-6) {
            return AxisAngle(Vec3f(0f, 0f, 1f), 0f)
        }

        val invLength = 1.0 / length
        val axis = Vec3f((qx * invLength).toFloat(), (qy * invLength).toFloat(), (qz * invLength).toFloat())
        val angle = (2.0 * acos(abs(qw))).toFloat()

        return AxisAngle(axis, angle)
    }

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