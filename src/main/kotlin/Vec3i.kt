package app.lyrablock.lkmath

import kotlin.math.sqrt

data class Vec3i(val x: Int, val y: Int, val z: Int): Vec3<Int> {
    operator fun plus(other: Vec3i) = Vec3i(x + other.x, y + other.y, z + other.z)
    operator fun plus(other: Vec3f) = Vec3f(x + other.x, y + other.y, z + other.z)
    operator fun plus(other: Vec3d) = Vec3d(x + other.x, y + other.y, z + other.z)

    operator fun times(other: Int) = Vec3i(x * other, y * other, z * other)
    operator fun times(other: Float) = Vec3f(x * other, y * other, z * other)
    operator fun times(other: Double) = Vec3d(x * other, y * other, z * other)

    operator fun div(other: Int) = Vec3i(x / other, y / other, z / other)
    operator fun div(other: Float) = Vec3f(x / other, y / other, z / other)
    operator fun div(other: Double) = Vec3d(x / other, y / other, z / other)

    fun floorDiv(other: Int) = Vec3i(x.floorDiv(other), y.floorDiv(other), z.floorDiv(other))

    operator fun rem(other: Int) = Vec3i(x % other, y % other, z % other)

    fun mod(other: Int) = Vec3i(x.mod(other), y.mod(other), z.mod(other))

    operator fun unaryMinus() = Vec3i(-x, -y, -z)

    operator fun minus(other: Vec3i) = this + (-other)

    operator fun get(index: Int) = when(index) {
        0 -> x
        1 -> y
        2 -> z
        else -> throw IndexOutOfBoundsException("Index $index out of bounds for Vec3i")
    }

    operator fun iterator() = arrayOf(x, y, z).iterator()

    fun applyEach(func: (Int) -> Int) = Vec3i(func(x), func(y), func(z))

    infix fun dot(other: Vec3i): Int =
        x * other.x + y * other.y + z * other.z

    infix fun dot(other: Vec3f): Float =
        x * other.x + y * other.y + z * other.z

    infix fun dot(other: Vec3d): Double =
        x * other.x + y * other.y + z * other.z

    infix fun cross(other: Vec3i) = Vec3i(
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )

    infix fun cross(other: Vec3f) = Vec3f(
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )

    infix fun cross(other: Vec3d) = Vec3d(
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )

    override fun toVec3i() = this

    override fun roundToVec3i() = this

    override fun toVec3f() = Vec3f(x.toFloat(), y.toFloat(), z.toFloat())

    override fun toVec3d() = Vec3d(x.toDouble(), y.toDouble(), z.toDouble())

    override val squared
        get() = this dot this

    override val length
        get() = sqrt(squared.toDouble())

    companion object {
        operator fun Int.times(vec: Vec3i) = vec * this
    }

    val xy get() = Vec2i(x, y)
    val xz get() = Vec2i(x, z)
    val yz get() = Vec2i(y, z)
}