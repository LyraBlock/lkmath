package app.lyrablock.lkmath.transformation

import app.lyrablock.lkmath.Vec3d
import app.lyrablock.lkmath.Vec3f

interface Rotation {
    fun toMat3x3f(): Mat3x3f
    fun toEulerXYZ(): EulerXYZ
    fun toAxisAngle(): AxisAngle
    fun transform(vec: Vec3f): Vec3f
    fun transform(vec: Vec3d): Vec3d
    fun transform(vecs: List<Vec3f>): List<Vec3f>
    fun transform(vecs: List<Vec3d>): List<Vec3d>
}