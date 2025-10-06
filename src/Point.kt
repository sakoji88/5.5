import kotlin.math.*

// точка на плоскости
class Point(val x: Double, val y: Double) {
    // расстояние до другой точки
    fun distance(other: Point) = sqrt((x - other.x).pow(2) + (y - other.y).pow(2))
}