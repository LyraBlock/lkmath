package app.lyrablock.lkmath.transformation

import app.lyrablock.lkmath.transformation.Quaternion4f
import app.lyrablock.lkmath.Vec3d
import app.lyrablock.lkmath.Vec3f
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.sqrt

data class Quaternion4d(val w: Double, val x: Double, val y: Double, val z: Double) : Quaternion<Double>, Rotation {
    operator fun plus(other: Quaternion4d) = Quaternion4d(w + other.w, x + other.x, y + other.y, z + other.z)
    operator fun plus(other: Quaternion4f) = Quaternion4d(w + other.w, x + other.x, y + other.y, z + other.z)

    operator fun minus(other: Quaternion4d) = Quaternion4d(w - other.w, x - other.x, y - other.y, z - other.z)
    operator fun minus(other: Quaternion4f) = Quaternion4d(w - other.w, x - other.x, y - other.y, z - other.z)

    operator fun times(other: Double) = Quaternion4d(w * other, x * other, y * other, z * other)
    operator fun times(other: Float) = Quaternion4d(w * other, x * other, y * other, z * other)

    operator fun div(other: Double) = Quaternion4d(w / other, x / other, y / other, z / other)
    operator fun div(other: Float) = Quaternion4d(w / other, x / other, y / other, z / other)

    operator fun unaryMinus() = Quaternion4d(-w, -x, -y, -z)

    fun times(other: Quaternion4d): Quaternion4d {
        return Quaternion4d(
            w * other.w - x * other.x - y * other.y - z * other.z,
            w * other.x + x * other.w + y * other.z - z * other.y,
            w * other.y - x * other.z + y * other.w + z * other.x,
            w * other.z + x * other.y - y * other.x + z * other.w
        )
    }

    fun times(other: Quaternion4f): Quaternion4d {
        return Quaternion4d(
            w * other.w - x * other.x - y * other.y - z * other.z,
            w * other.x + x * other.w + y * other.z - z * other.y,
            w * other.y - x * other.z + y * other.w + z * other.x,
            w * other.z + x * other.y - y * other.x + z * other.w
        )
    }

    fun conjugate(): Quaternion4d = Quaternion4d(w, -x, -y, -z)

    fun inverse(): Quaternion4d {
        val normSquared = squared
        return if (normSquared == 0.0) this else conjugate() / normSquared
    }

    infix fun dot(other: Quaternion4d): Double =
        w * other.w + x * other.x + y * other.y + z * other.z
    infix fun dot(other: Quaternion4f): Double =
        w * other.w + x * other.x + y * other.y + z * other.z

    fun normalize(): Quaternion4d {
        val len = length
        return if (len == 0.0 || len == 1.0) this else this / len
    }

    fun toAxisAngleFloat(): Pair<Vec3f, Float> {
        val qw = w.toFloat()
        val qx = x.toFloat()
        val qy = y.toFloat()
        val qz = z.toFloat()

        val angle = 2f * acos(abs(qw).coerceIn(-1f, 1f))
        val s = sqrt(1f - qw * qw)
        val axis = if (s < 1e-6f) Vec3f(0f, 0f, 1f) else Vec3f(qx / s, qy / s, qz / s)
        return axis to angle
    }

    private fun quaternion4fToAxisAngle(q: Quaternion4f): AxisAngle {
        val (axis, angle) = q.toAxisAngleFloat()
        return AxisAngle(axis, angle)
    }

    override fun toMat3x3f(): Mat3x3f {
        val normalized = this.toQuaternion4f().normalize()
        val (w, x, y, z) = normalized

        val xx = x * x
        val yy = y * y
        val zz = z * z
        val xy = x * y
        val xz = x * z
        val yz = y * z
        val wx = w * x
        val wy = w * y
        val wz = w * z

        return Mat3x3f(
            1f - 2f * (yy + zz), 2f * (xy - wz),       2f * (xz + wy),
            2f * (xy + wz),       1f - 2f * (xx + zz), 2f * (yz - wx),
            2f * (xz - wy),       2f * (yz + wx),       1f - 2f * (xx + yy)
        )
    }

    override fun toEulerXYZ(): EulerXYZ {
        val normalized = this.toQuaternion4f().normalize()
        val (w, x, y, z) = normalized

        // Convert quaternion to Euler angles
        val sinr_cosp = 2f * (w * x + y * z)
        val cosr_cosp = 1f - 2f * (x * x + y * y)
        val roll = atan2(sinr_cosp, cosr_cosp).toDouble()

        var sinp = 2f * (w * y - z * x)
        if (sinp > 1f) sinp = 1f
        if (sinp < -1f) sinp = -1f
        val pitch = asin(sinp).toDouble()

        val siny_cosp = 2f * (w * z + x * y)
        val cosy_cosp = 1f - 2f * (y * y + z * z)
        val yaw = atan2(siny_cosp, cosy_cosp).toDouble()

        return EulerXYZ(roll, pitch, yaw)
    }

    override fun toAxisAngle(): AxisAngle {
        val (axis, angle) = this.toQuaternion4f().toAxisAngleFloat()
        return AxisAngle(axis, angle)
    }

    override fun transform(vec: Vec3f): Vec3f {
        return this.toQuaternion4f().transform(vec)
    }

    override fun transform(vec: Vec3d): Vec3d {
        return transform(vec.toVec3f()).toVec3d()
    }

    override fun transform(vecs: List<Vec3f>): List<Vec3f> = vecs.map { transform(it) }

    override fun transform(vecs: List<Vec3d>): List<Vec3d> = vecs.map { transform(it) }

    override fun toQuaternion4f() = Quaternion4f(w.toFloat(), x.toFloat(), y.toFloat(), z.toFloat())

    override fun toQuaternion4d() = this

    override val squared: Double
        get() = dot(this)

    override val length: Double
        get() = sqrt(squared)

    companion object {
        operator fun Double.times(q: Quaternion4d) = q * this
    }
}