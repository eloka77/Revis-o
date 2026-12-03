import java.io.File

data class Jogador(val nome: String, val pontos: Int)

fun main() {
    val arquivoRanking = File("ranking.txt")
    if (!arquivoRanking.exists()) {
        arquivoRanking.writeText(
            """
            Jogador1;1500
            Jogador2;2300
            Jogador3;1850
            Jogador4;1200
            Jogador5;2100
            """.trimIndent() + System.lineSeparator()
        )
    }

    val jogadores = arquivoRanking.readLines()
        .filter { it.isNotBlank() }
        .mapNotNull { linha ->
            val partes = linha.split(";")
            val nome = partes.getOrNull(0)?.trim()
            val pontos = partes.getOrNull(1)?.trim()?.toIntOrNull()
            if (!nome.isNullOrEmpty() && pontos != null) Jogador(nome, pontos) else null
        }
        .toMutableList()

    print("Digite o nome do novo jogador: ")
    val novoNome = readln().trim()

    print("Digite a pontuação de $novoNome: ")
    val novosPontos = readln().trim().toIntOrNull() ?: 0

    if (novoNome.isNotEmpty()) {
        jogadores.add(Jogador(novoNome, novosPontos))
    }

    val top5 = jogadores
        .sortedByDescending { it.pontos }
        .take(5)

    arquivoRanking.writeText(
        top5.joinToString(System.lineSeparator()) { "${it.nome};${it.pontos}" } +
                if (top5.isNotEmpty()) System.lineSeparator() else ""
    )

    println("\nTop 5 atualizado em ranking.txt:")
    top5.forEachIndexed { indice, jogador ->
        println("${indice + 1}º - ${jogador.nome}: ${jogador.pontos} pts")
    }
}