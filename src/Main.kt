fun main() {
    println("=== 1. Удаление дубликатов из списка ===")
    val source = listOf(1, 2, 3, 2, 4, 1, 5, 3, 5)
    println("Исходный список: $source")
    println("Без дубликатов:  ${source.distinct()}")



    println("\n=== 2. Функция to_set() ===")

    val (set1, size1) = to_set("hello")
    println("Строка \"hello\"        -> $set1, мощность = $size1")

    val (set2, size2) = to_set(listOf(1, 2, 2, 3, 3, 3, 4))
    println("Список [1,2,2,3,3,3,4] -> $set2, мощность = $size2")

    val (set3, size3) = to_set("1,2,3,2,1")
    println("Строка \"1,2,3,2,1\"    -> $set3, мощность = $size3")



    println("\n=== 3. Словарь-матрёшка ===")

    val matryoshka: Map<String, Any> = mapOf(
        "42" to mapOf(
            "3.14" to mapOf(
                "1+2i" to mapOf(
                    "[]" to mapOf(
                        "(1,)" to "Ok!"
                    )
                )
            )
        )
    )

    println("Полная структура: $matryoshka")

    @Suppress("UNCHECKED_CAST")
    val finalString = ((((matryoshka["42"] as Map<String, Any>)["3.14"] as Map<String, Any>)
        ["1+2i"] as Map<String, Any>)["[]"] as Map<String, Any>)["(1,)"]

    println("Конечная строка: $finalString")
}

@Suppress("FunctionName")
fun to_set(input: Any): Pair<Set<Any>, Int> {
    val set: Set<Any> = when (input) {
        is String -> {
            val parts = input.split(",", " ").filter { it.isNotBlank() }
            val numbers = parts.mapNotNull { it.toIntOrNull() }
            if (parts.isNotEmpty() && numbers.size == parts.size) numbers.toSet()
            else input.toSet()
        }
        is List<*> -> input.filterNotNull().toSet()
        else -> throw IllegalArgumentException("to_set() принимает строку или список")
    }
    return set to set.size
}