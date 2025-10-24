package app.lyrablock.lkmath

interface Vec3<T: Number> {
    fun toVec3i(): Vec3i
    fun roundToVec3i(): Vec3i
    fun toVec3f(): Vec3f
    fun toVec3d(): Vec3d
    val squared: T
    val length: Double
}