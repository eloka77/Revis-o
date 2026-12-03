import java.io.File

fun main() {
    val nomes = arrayOf("Ana", "Bruno", "Carla", "Diego")
    val notas = Array(4) { DoubleArray(3) }

    notas[0] = doubleArrayOf(8.0, 7.5, 8.5)
    notas[1] = doubleArrayOf(5.0, 6.0, 5.5)
    notas[2] = doubleArrayOf(9.0, 8.5, 9.5)
    notas[3] = doubleArrayOf(6.5, 7.0, 7.5)

    val linhasRelatorio = mutableListOf<String>()

    for (i in nomes.indices) {
        val media = notas[i].average()
        val situacao = if (media >= 7.0) "Aprovado" else "Reprovado"
        val linha = "Aluno: ${nomes[i]} | Média: ${"%.1f".format(media)} | Situação: $situacao"
        linhasRelatorio.add(linha)
    }

    val arquivoBoletim = File("boletim_final.txt")
    arquivoBoletim.writeText(linhasRelatorio.joinToString(System.lineSeparator()) + System.lineSeparator())

    println("Relatório salvo em boletim_final.txt:")
    linhasRelatorio.forEach { println(it) }
}