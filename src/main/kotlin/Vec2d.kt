package app.lyrablock.lkmath

import kotlin.math.roundToInt
import kotlin.math.sqrt

data class Vec2d(val x: Double, val y: Double): Vec2<Double> {
    operator fun plus(other: Vec2d) = Vec2d(x + other.x, y + other.y)
    operator fun plus(other: Vec2i) = Vec2d(x + other.x, y + other.y)
    operator fun plus(other: Vec2f) = Vec2d(x + other.x, y + other.y)
    operator fun times(other: Double) = Vec2d(x * other, y * other)
    operator fun times(other: Int) = Vec2d(x * other, y * other)
    operator fun times(other: Float) = Vec2d(x * other, y * other)  // Double * Float -> Double
    operator fun div(other: Double) = Vec2d(x / other, y / other)
    operator fun div(other: Int) = Vec2d(x / other, y / other)
    operator fun div(other: Float) = Vec2d(x / other, y / other)  // Double / Float -> Double
    operator fun rem(other: Double) = Vec2d(x % other, y % other)
    operator fun rem(other: Int) = Vec2d(x % other, y % other)
    operator fun rem(other: Float) = Vec2d(x % other, y % other)  // Double % Float -> Double
    fun mod(other: Double) = Vec2d(x.mod(other), y.mod(other))
    fun mod(other: Float) = Vec2d(x.mod(other), y.mod(other))  // Double mod Float -> Double
    operator fun unaryMinus() = Vec2d(-x, -y)
    operator fun minus(other: Vec2d) = Vec2d(x - other.x, y - other.y)
    operator fun minus(other: Vec2i) = Vec2d(x - other.x, y - other.y)
    operator fun minus(other: Vec2f) = Vec2d(x - other.x, y - other.y)  // Double - Float -> Double
    operator fun get(index: Int) = when(index) {
        0 -> x
        1 -> y
        else -> throw IndexOutOfBoundsException("Index $index out of bounds for Vec2d")
    }
    operator fun iterator() = arrayOf(x, y).iterator()

    fun applyEach(func: (Double) -> Double) = Vec2d(func(x), func(y))
    fun flip() = Vec2d(y, x)

    infix fun dot(other: Vec2d): Double =
        x * other.x + y * other.y
    infix fun dot(other: Vec2i): Double =
        x * other.x + y * other.y
    infix fun dot(other: Vec2f): Double =
        x * other.x + y * other.y

    override fun toVec2i() = Vec2i(x.toInt(), y.toInt())

    override fun roundToVec2i() = Vec2i(x.roundToInt(), y.roundToInt())

    override fun toVec2f() = Vec2f(x.toFloat(), y.toFloat())

    override fun toVec2d() = this

    override val squared
        get() = this dot this

    override val length
        get() = sqrt(squared)
}

