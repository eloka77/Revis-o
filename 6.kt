import java.io.File

fun main() {
    val arquivoEntrada = File("senhas.txt")
    val arquivoAprovadas = File("senhas_aprovadas.txt")

    if (!arquivoEntrada.exists()) {
        arquivoEntrada.writeText(
            """
            12345
            senhaForte1
            abc
            kotlin2026
            qwerty
            superSegura99
            """.trimIndent() + System.lineSeparator()
        )
    }

    arquivoAprovadas.writeText("")

    arquivoEntrada.forEachLine { senha ->
        val limpa = senha.trim()
        if (limpa.length < 6) {
            return@forEachLine
        }
        arquivoAprovadas.appendText("$limpa${System.lineSeparator()}")
    }

    println("Validação concluída. Senhas válidas salvas em senhas_aprovadas.txt.")
}