import java.io.File

fun main() {
    val arquivoEntrada = File("consumo_energia.txt")

    if (!arquivoEntrada.exists()) {
        println("Erro: O arquivo consumo_energia.txt não foi encontrado.")
        return
    }

    val linhas = arquivoEntrada.readLines()
        .map { it.trim() }
        .filter { it.isNotEmpty() }

    if (linhas.size < 4) {
        println("Erro: O arquivo consumo_energia.txt deve conter ao menos 4 linhas de produção.")
        return
    }

    val matrizConsumo = Array(4) { DoubleArray(5) }
    for (i in 0 until 4) {
        val valores = linhas[i].split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        if (valores.size < 5) {
            println("Erro: A linha ${i + 1} não possui 5 valores de turno.")
            return
        }

        for (j in 0 until 5) {
            val consumo = valores[j].toDoubleOrNull()
            if (consumo == null) {
                println("Erro: Valor inválido '${valores[j]}' na linha ${i + 1}, turno ${j + 1}.")
                return
            }
            matrizConsumo[i][j] = consumo
        }
    }

    val totaisPorLinha = DoubleArray(4)
    var totalFabrica = 0.0
    var falhaCritica = false

    for (i in 0 until 4) {
        var somaLinha = 0.0

        for (j in 0 until 5) {
            val leitura = matrizConsumo[i][j]

            if (leitura < 0.0) {
                println("FALHA CRÍTICA: Erro de leitura na Linha ${i + 1}, Turno ${j + 1}!")
                falhaCritica = true
                break
            }

            if (leitura == 0.0) {
                continue
            }

            somaLinha += leitura
        }

        if (falhaCritica) {
            break
        }

        totaisPorLinha[i] = somaLinha
        totalFabrica += somaLinha
    }

    if (falhaCritica) {
        println("Análise interrompida devido a falha crítica de leitura.")
        return
    }

    val arquivoRelatorio = File("relatorio_consumo.txt")
    val nl = System.lineSeparator()

    arquivoRelatorio.writeText("=== RELATÓRIO DE CONSUMO ENERGÉTICO ===$nl")

    for (i in 0 until 4) {
        arquivoRelatorio.appendText("Linha ${i + 1}: ${"%.2f".format(totaisPorLinha[i])} kWh$nl")
    }

    arquivoRelatorio.appendText("Total Geral da Fábrica: ${"%.2f".format(totalFabrica)} kWh$nl")

    println("Análise concluída com sucesso. Relatório salvo em relatorio_consumo.txt.")
}