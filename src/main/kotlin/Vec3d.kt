package app.lyrablock.lkmath

import kotlin.math.roundToInt
import kotlin.math.sqrt

data class Vec3d(val x: Double, val y: Double, val z: Double): Vec3<Double> {
    operator fun plus(other: Vec3d) =
        Vec3d(x + other.x, y + other.y, z + other.z)
    operator fun plus(other: Vec3i) =
        Vec3d(x + other.x, y + other.y, z + other.z)
    operator fun plus(other: Vec3f) =
        Vec3d(x + other.x, y + other.y, z + other.z)

    operator fun times(other: Double) =
        Vec3d(x * other, y * other, z * other)
    operator fun times(other: Int) =
        Vec3d(x * other, y * other, z * other)
    operator fun times(other: Float) =
        Vec3d(x * other, y * other, z * other)  // Double * Float -> Double
    operator fun div(other: Double) =
        Vec3d(x / other, y / other, z / other)
    operator fun div(other: Int) =
        Vec3d(x / other, y / other, z / other)
    operator fun div(other: Float) =
        Vec3d(x / other, y / other, z / other)  // Double / Float -> Double
    operator fun rem(other: Double) =
        Vec3d(x % other, y % other, z % other)
    operator fun rem(other: Int) =
        Vec3d(x % other, y % other, z % other)
    operator fun rem(other: Float) =
        Vec3d(x % other, y % other, z % other)  // Double % Float -> Double
    fun mod(other: Double) =
        Vec3d(x.mod(other), y.mod(other), z.mod(other))
    fun mod(other: Float) =
        Vec3d(x.mod(other), y.mod(other), z.mod(other))  // Double mod Float -> Double
    operator fun unaryMinus() =
        Vec3d(-x, -y, -z)
    operator fun minus(other: Vec3d) = Vec3d(x - other.x, y - other.y, z - other.z)
    operator fun minus(other: Vec3i) = Vec3d(x - other.x, y - other.y, z - other.z)
    operator fun minus(other: Vec3f) = Vec3d(x - other.x, y - other.y, z - other.z)  // Double - Float -> Double

    operator fun get(index: Int) = when(index) {
        0 -> x
        1 -> y
        2 -> z
        else -> throw IndexOutOfBoundsException("Index $index out of bounds for Vec3d")
    }

    operator fun iterator() = arrayOf(x, y, z).iterator()

    fun applyEach(func: (Double) -> Double) = Vec3d(func(x), func(y), func(z))

    infix fun dot(other: Vec3d): Double =
        x * other.x + y * other.y + z * other.z
    infix fun dot(other: Vec3i): Double =
        x * other.x + y * other.y + z * other.z
    infix fun dot(other: Vec3f): Double =
        x * other.x + y * other.y + z * other.z

    infix fun cross(other: Vec3d) = Vec3d(
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )
    infix fun cross(other: Vec3i) = Vec3d(
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )
    infix fun cross(other: Vec3f) = Vec3d(  // Double cross Float -> Double
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )

    override fun toVec3i() = Vec3i(x.toInt(), y.toInt(), z.toInt())

    override fun roundToVec3i() = Vec3i(x.roundToInt(), y.roundToInt(), z.roundToInt())

    override fun toVec3f() = Vec3f(x.toFloat(), y.toFloat(), z.toFloat())

    override fun toVec3d() = this

    override val squared
        get() = this dot this

    override val length
        get() = sqrt(squared)

    fun normalize() = this / length

    companion object {
        operator fun Double.times(vec: Vec3d) = vec * this
    }

    val xy get() = Vec2d(x, y)
    val xz get() = Vec2d(x, z)
    val yz get() = Vec2d(y, z)
}