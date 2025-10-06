import kotlin.math.*

// треугольник с тремя вершинами
class Triangle(val a: Point, val b: Point, val c: Point) {
    private val sideAB = a.distance(b)
    private val sideBC = b.distance(c)
    private val sideCA = c.distance(a)
    private val perimeter = sideAB + sideBC + sideCA

    // площадь по формуле Герона
    fun area(): Double {
        val s = perimeter / 2.0
        return sqrt(s * (s - sideAB) * (s - sideBC) * (s - sideCA))
    }

    // возвращает центр и радиус вписанной окружности
    fun inscribedCircle(): Pair<Point, Double> {
        val centerX = (sideAB * c.x + sideBC * a.x + sideCA * b.x) / perimeter
        val centerY = (sideAB * c.y + sideBC * a.y + sideCA * b.y) / perimeter

        val radius = area() / (perimeter / 2.0)

        return Pair(Point(centerX, centerY), radius)
    }
}