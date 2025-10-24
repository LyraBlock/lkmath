package app.lyrablock.lkmath

import kotlin.math.sqrt

data class Vec2i(val x: Int, val y: Int): Vec2<Int> {
    operator fun plus(other: Vec2i) =
        Vec2i(x + other.x, y + other.y)
    operator fun plus(other: Vec2f) =
        Vec2f(x + other.x, y + other.y)
    operator fun plus(other: Vec2d) =
        Vec2d(x + other.x, y + other.y)
    operator fun times(other: Int) =
        Vec2i(x * other, y * other)
    operator fun times(other: Float) =
        Vec2f(x * other, y * other)
    operator fun times(other: Double) =
        Vec2d(x * other, y * other)
    operator fun div(other: Int) =
        Vec2i(x / other, y / other)
    operator fun div(other: Float) =
        Vec2f(x / other, y / other)
    operator fun div(other: Double) =
        Vec2d(x / other, y / other)
    fun floorDiv(other: Int) =
        Vec2i(x.floorDiv(other), y.floorDiv(other))
    operator fun rem(other: Int) =
        Vec2i(x % other, y % other)
    operator fun rem(other: Float) =
        Vec2f(x % other, y % other)
    fun mod(other: Int) =
        Vec2i(x.mod(other), y.mod(other))
    operator fun unaryMinus() =
        Vec2i(-x, -y)
    operator fun minus(other: Vec2i) = this + (-other)
    operator fun minus(other: Vec2f) = this + (-other)
    operator fun minus(other: Vec2d) = this + (-other)
    operator fun get(index: Int) = when(index) {
        0 -> x
        1 -> y
        else -> throw IndexOutOfBoundsException("Index $index out of bounds for Vec2i")
    }
    operator fun iterator() = arrayOf(x, y).iterator()

    fun applyEach(func: (Int) -> Int) = Vec2i(func(x), func(y))

    infix fun dot(other: Vec2i): Int =
        x * other.x + y * other.y
    infix fun dot(other: Vec2f): Float =
        x * other.x + y * other.y
    infix fun dot(other: Vec2d): Double =
        x * other.x + y * other.y

    override fun toVec2i() = this

    override fun roundToVec2i() = this

    override fun toVec2f() = Vec2f(x.toFloat(), y.toFloat())

    override fun toVec2d() = Vec2d(x.toDouble(), y.toDouble())

    override val squared
        get() = this dot this

    override val length
        get() = sqrt(squared.toDouble())
}