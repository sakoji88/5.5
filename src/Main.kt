// ввод координат точки с проверкой
fun readPoint(name: String): Point {
    while (true) {
        try {
            print("Введите координаты точки $name (x y): ")
            val input = readLine()?.trim()?.split(" ") ?: throw IllegalArgumentException("Пустой ввод")
            require(input.size == 2) { "Нужно два числа через пробел" }
            return Point(input[0].toDouble(), input[1].toDouble())
        } catch (e: Exception) {
            println("Ошибка: ${e.message}. Повторите ввод.")
        }
    }
}

fun main() {
    println("=== Вписанная окружность треугольника ===\n")

    val pointA = readPoint("A")
    val pointB = readPoint("B")
    val pointC = readPoint("C")

    val triangle = Triangle(pointA, pointB, pointC)
    val (center, radius) = triangle.inscribedCircle()

    println("\nЦентр: (${center.x}, ${center.y})")
    println("Радиус: $radius");
}