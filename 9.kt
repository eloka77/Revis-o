import java.io.File

fun main() {
    val arquivoEstoque = File("estoque_galpao.txt")
    if (!arquivoEstoque.exists()) {
        arquivoEstoque.writeText(
            """
            12,-1,8,5
            4,10,-1,0
            7,3,9,2
            """.trimIndent() + System.lineSeparator()
        )
    }

    val linhas = arquivoEstoque.readLines()
        .map { it.trim() }
        .filter { it.isNotEmpty() }

    if (linhas.size < 3) {
        println("Arquivo estoque_galpao.txt precisa ter ao menos 3 linhas.")
        return
    }

    val matriz = Array(3) { IntArray(4) }
    for (i in 0 until 3) {
        val valores = linhas[i].split(",").mapNotNull { it.trim().toIntOrNull() }
        for (j in 0 until 4) {
            matriz[i][j] = valores.getOrElse(j) { 0 }
        }
    }

    auditoria@ for (linha in 0 until 3) {
        for (coluna in 0 until 4) {
            val quantidade = matriz[linha][coluna]
            if (quantidade == -1) {
                continue
            }
            if (quantidade == 0) {
                println("ALERTA CRÍTICO: Ruptura de estoque na linha $linha, coluna $coluna!")
                break@auditoria
            }
        }
    }
}