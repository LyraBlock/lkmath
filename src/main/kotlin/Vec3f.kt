package app.lyrablock.lkmath

import kotlin.math.roundToInt
import kotlin.math.sqrt

data class Vec3f(val x: Float, val y: Float, val z: Float): Vec3<Float> {
    operator fun plus(other: Vec3f) =
        Vec3f(x + other.x, y + other.y, z + other.z)
    operator fun plus(other: Vec3i) =
        Vec3f(x + other.x, y + other.y, z + other.z)
    operator fun plus(other: Vec3d) =
        Vec3d(x + other.x, y + other.y, z + other.z)  // Float + Double -> Double

    operator fun times(other: Float) =
        Vec3f(x * other, y * other, z * other)
    operator fun times(other: Int) =
        Vec3f(x * other, y * other, z * other)
    operator fun times(other: Double) =
        Vec3d(x * other, y * other, z * other)  // Float * Double -> Double
    operator fun div(other: Float) =
        Vec3f(x / other, y / other, z / other)
    operator fun div(other: Int) =
        Vec3f(x / other, y / other, z / other)
    operator fun div(other: Double) =
        Vec3d(x / other, y / other, z / other)  // Float / Double -> Double
    operator fun rem(other: Float) =
        Vec3f(x % other, y % other, z % other)
    operator fun rem(other: Int) =
        Vec3f(x % other, y % other, z % other)
    operator fun rem(other: Double) =
        Vec3d(x % other, y % other, z % other)  // Float % Double -> Double
    fun mod(other: Float) =
        Vec3f(x.mod(other), y.mod(other), z.mod(other))
    fun mod(other: Double) =
        Vec3d(x.mod(other), y.mod(other), z.mod(other))  // Float mod Double -> Double
    operator fun unaryMinus() =
        Vec3f(-x, -y, -z)
    operator fun minus(other: Vec3f) = Vec3f(x - other.x, y - other.y, z - other.z)
    operator fun minus(other: Vec3i) = Vec3f(x - other.x, y - other.y, z - other.z)
    operator fun minus(other: Vec3d) = Vec3d(x - other.x, y - other.y, z - other.z)  // Float - Double -> Double

    operator fun get(index: Int) = when(index) {
        0 -> x
        1 -> y
        2 -> z
        else -> throw IndexOutOfBoundsException("Index $index out of bounds for Vec3f")
    }

    operator fun iterator() = arrayOf(x, y, z).iterator()

    fun applyEach(func: (Float) -> Float) = Vec3f(func(x), func(y), func(z))

    infix fun dot(other: Vec3f): Float =
        x * other.x + y * other.y + z * other.z
    infix fun dot(other: Vec3i): Float =
        x * other.x + y * other.y + z * other.z
    infix fun dot(other: Vec3d): Double =  // Float dot Double -> Double
        x * other.x + y * other.y + z * other.z

    infix fun cross(other: Vec3f) = Vec3f(
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )
    infix fun cross(other: Vec3i) = Vec3f(
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )
    infix fun cross(other: Vec3d) = Vec3d(  // Float cross Double -> Double
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )

    override fun toVec3i() = Vec3i(x.toInt(), y.toInt(), z.toInt())

    override fun roundToVec3i() = Vec3i(x.roundToInt(), y.roundToInt(), z.roundToInt())

    override fun toVec3f() = this

    override fun toVec3d() = Vec3d(x.toDouble(), y.toDouble(), z.toDouble())

    override val squared
        get() = this dot this

    override val length
        get() = sqrt(squared.toDouble())

    fun normalize() = this / length

    companion object {
        operator fun Float.times(vec: Vec3f) = vec * this
    }

    val xy get() = Vec2f(x, y)
    val xz get() = Vec2f(x, z)
    val yz get() = Vec2f(y, z)
}