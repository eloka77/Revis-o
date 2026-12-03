import java.io.File

fun main() {
    val arquivo = File("poema.txt")

    if (!arquivo.exists()) {
        arquivo.writeText(
            """
            No silêncio da noite clara,
            A brisa passa devagar,
            Leva o eco das palavras,
            Que o tempo não vai apagar,
            E acende a luz de um novo dia.
            """.trimIndent() + System.lineSeparator()
        )
    }

    if (arquivo.exists()) {
        val linhas = arquivo.readLines()
        val totalCaracteres = arquivo.readText().length

        println("Total de linhas: ${linhas.size}")
        println("Total de caracteres: $totalCaracteres")
    } else {
        println("Arquivo não encontrado.")
    }
}