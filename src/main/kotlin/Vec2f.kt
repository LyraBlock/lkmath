package app.lyrablock.lkmath

import kotlin.math.roundToInt
import kotlin.math.sqrt

data class Vec2f(val x: Float, val y: Float): Vec2<Float> {
    operator fun plus(other: Vec2f) =
        Vec2f(x + other.x, y + other.y)
    operator fun plus(other: Vec2i) =
        Vec2f(x + other.x, y + other.y)
    operator fun plus(other: Vec2d) =
        Vec2d(x + other.x, y + other.y)
    operator fun times(other: Float) =
        Vec2f(x * other, y * other)
    operator fun times(other: Int) =
        Vec2f(x * other, y * other)
    operator fun times(other: Double) =
        Vec2d(x * other, y * other)
    operator fun div(other: Float) =
        Vec2f(x / other, y / other)
    operator fun div(other: Int) =
        Vec2f(x / other, y / other)
    operator fun div(other: Double) =
        Vec2d(x / other, y / other)
    operator fun rem(other: Float) =
        Vec2f(x % other, y % other)
    operator fun rem(other: Int) =
        Vec2f(x % other, y % other)
    operator fun rem(other: Double) =
        Vec2d(x % other, y % other)
    fun mod(other: Float) =
        Vec2f(x.mod(other), y.mod(other))
    fun mod(other: Double) =
        Vec2d(x.mod(other), y.mod(other))
    operator fun unaryMinus() =
        Vec2f(-x, -y)
    operator fun minus(other: Vec2f) = Vec2f(x - other.x, y - other.y)
    operator fun minus(other: Vec2i) = Vec2f(x - other.x, y - other.y)
    operator fun minus(other: Vec2d) = Vec2d(x - other.x, y - other.y)  // Float - Double -> Double
    operator fun get(index: Int) = when(index) {
        0 -> x
        1 -> y
        else -> throw IndexOutOfBoundsException("Index $index out of bounds for Vec2f")
    }
    operator fun iterator() = arrayOf(x, y).iterator()

    fun applyEach(func: (Float) -> Float) = Vec2f(func(x), func(y))

    infix fun dot(other: Vec2f): Float =
        x * other.x + y * other.y
    infix fun dot(other: Vec2i): Float =
        x * other.x + y * other.y
    infix fun dot(other: Vec2d): Double =  // Float dot Double -> Double
        x * other.x + y * other.y

    override fun toVec2i() = Vec2i(x.toInt(), y.toInt())

    override fun roundToVec2i() = Vec2i(x.roundToInt(), y.roundToInt())

    override fun toVec2f() = this

    override fun toVec2d() = Vec2d(x.toDouble(), y.toDouble())

    override val squared
        get() = this dot this

    override val length
        get() = sqrt(squared.toDouble())
}