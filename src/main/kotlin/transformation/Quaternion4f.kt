package app.lyrablock.lkmath.transformation

import app.lyrablock.lkmath.Vec3d
import app.lyrablock.lkmath.Vec3f
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.sqrt

data class Quaternion4f(val w: Float, val x: Float, val y: Float, val z: Float) : Quaternion<Float>, Rotation {
    operator fun plus(other: Quaternion4f) = Quaternion4f(w + other.w, x + other.x, y + other.y, z + other.z)
    operator fun plus(other: Quaternion4d) = Quaternion4d(w + other.w, x + other.x, y + other.y, z + other.z)

    operator fun minus(other: Quaternion4f) = Quaternion4f(w - other.w, x - other.x, y - other.y, z - other.z)
    operator fun minus(other: Quaternion4d) = Quaternion4d(w - other.w, x - other.x, y - other.y, z - other.z)

    operator fun times(other: Float) = Quaternion4f(w * other, x * other, y * other, z * other)
    operator fun times(other: Double) = Quaternion4d(w * other, x * other, y * other, z * other)

    operator fun div(other: Float) = Quaternion4f(w / other, x / other, y / other, z / other)
    operator fun div(other: Double) = Quaternion4d(w / other, x * other, y * other, z * other)

    operator fun unaryMinus() = Quaternion4f(-w, -x, -y, -z)

    fun times(other: Quaternion4f): Quaternion4f {
        return Quaternion4f(
            w * other.w - x * other.x - y * other.y - z * other.z,
            w * other.x + x * other.w + y * other.z - z * other.y,
            w * other.y - x * other.z + y * other.w + z * other.x,
            w * other.z + x * other.y - y * other.x + z * other.w
        )
    }

    fun times(other: Quaternion4d): Quaternion4d {
        return Quaternion4d(
            w * other.w - x * other.x - y * other.y - z * other.z,
            w * other.x + x * other.w + y * other.z - z * other.y,
            w * other.y - x * other.z + y * other.w + z * other.x,
            w * other.z + x * other.y - y * other.x + z * other.w
        )
    }

    fun conjugate(): Quaternion4f = Quaternion4f(w, -x, -y, -z)

    fun inverse(): Quaternion4f {
        val normSquared = squared
        return if (normSquared == 0f) this else conjugate() / normSquared
    }

    infix fun dot(other: Quaternion4f): Float =
        w * other.w + x * other.x + y * other.y + z * other.z
    infix fun dot(other: Quaternion4d): Double =
        w * other.w + x * other.x + y * other.y + z * other.z

    fun normalize(): Quaternion4f {
        val len = length
        return if (len == 0.0 || len == 1.0) this else this / len.toFloat()
    }

    fun toAxisAngleFloat(): Pair<Vec3f, Float> {
        val angle = 2f * acos(w.coerceIn(-1f, 1f))
        val s = sqrt(1f - w * w)
        val axis = if (s < 1e-6f) Vec3f(0f, 0f, 1f) else Vec3f(x / s, y / s, z / s)
        return axis to angle
    }

    override fun toMat3x3f(): Mat3x3f {
        val normalized = this.normalize()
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
        val normalized = this.normalize()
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
        val (axis, angle) = toAxisAngleFloat()
        return AxisAngle(axis, angle)
    }

    override fun transform(vec: Vec3f): Vec3f {
        // Apply rotation using quaternion: v' = q * v * q_conjugate
        // We represent the vector as a quaternion with w=0
        val qv = Quaternion4f(0f, vec.x, vec.y, vec.z)
        val q_conj = this.conjugate()
        val rotated = this.times(qv).times(q_conj)
        return Vec3f(rotated.x, rotated.y, rotated.z)
    }

    override fun transform(vec: Vec3d): Vec3d {
        return transform(vec.toVec3f()).toVec3d()
    }

    override fun transform(vecs: List<Vec3f>): List<Vec3f> = vecs.map { transform(it) }

    override fun transform(vecs: List<Vec3d>): List<Vec3d> = vecs.map { transform(it) }

    override fun toQuaternion4f() = this

    override fun toQuaternion4d() = Quaternion4d(w.toDouble(), x.toDouble(), y.toDouble(), z.toDouble())

    override val squared: Float
        get() = dot(this)

    override val length: Double
        get() = sqrt(squared.toDouble())

    companion object {
        operator fun Float.times(q: Quaternion4f) = q * this
    }
}