package app.lyrablock.lkmath.transformation

import app.lyrablock.lkmath.transformation.Quaternion4d
import app.lyrablock.lkmath.transformation.Quaternion4f

interface Quaternion<T: Number> {
    fun toQuaternion4f(): Quaternion4f
    fun toQuaternion4d(): Quaternion4d
    val squared: T
    val length: Double
}