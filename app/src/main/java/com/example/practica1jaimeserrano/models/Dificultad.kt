enum class Dificultad(
    val min: Int,
    val max: Int,
    val operadores: List<String>
) {
    FACIL(0, 10, listOf("+", "-")),
    INTERMEDIO(0, 20, listOf("+", "-", "*")),
    AVANZADO(1, 50, listOf("+", "-", "*", "/"))
}