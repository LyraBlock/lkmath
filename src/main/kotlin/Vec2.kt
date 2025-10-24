package app.lyrablock.lkmath

interface Vec2<T: Number> {
    fun toVec2i(): Vec2i
    fun roundToVec2i(): Vec2i
    fun toVec2f(): Vec2f
    fun toVec2d(): Vec2d
    val squared: T
    val length: Double
}