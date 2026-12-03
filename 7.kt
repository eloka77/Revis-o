import java.io.File

fun main() {
    val turmaA = File("turma_a.txt")
    val turmaB = File("turma_b.txt")
    val listaGeral = File("lista_geral.txt")

    if (!turmaA.exists()) {
        turmaA.writeText("Lucas\nAna\nRafael\nBeatriz\n")
    }
    if (!turmaB.exists()) {
        turmaB.writeText("Mariana\nCarlos\nFernanda\nGabriel\n")
    }

    val alunosOrdenados = (turmaA.readLines() + turmaB.readLines())
        .map { it.trim() }
        .filter { it.isNotEmpty() }
        .sortedWith(String.CASE_INSENSITIVE_ORDER)

    listaGeral.writeText(
        alunosOrdenados.joinToString(System.lineSeparator()) +
                if (alunosOrdenados.isNotEmpty()) System.lineSeparator() else ""
    )

    println("Lista geral ordenada salva em lista_geral.txt:")
    alunosOrdenados.forEach { println("- $it") }
}