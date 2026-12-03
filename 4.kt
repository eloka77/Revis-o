import java.io.File

fun main() {
    val arquivoNumeros = File("numeros.txt")
    val arquivoPares = File("pares.txt")

    val todosNumeros = (1..50).joinToString(System.lineSeparator())
    arquivoNumeros.writeText(todosNumeros + System.lineSeparator())

    val pares = arquivoNumeros.readLines()
        .mapNotNull { it.trim().toIntOrNull() }
        .filter { it % 2 == 0 }

    arquivoPares.writeText(
        pares.joinToString(System.lineSeparator()) +
                if (pares.isNotEmpty()) System.lineSeparator() else ""
    )

    println("Arquivo pares.txt gerado com ${pares.size} números pares.")
}