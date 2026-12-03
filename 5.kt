import java.io.File

data class Funcionario(val nome: String, val salario: Double)

fun main() {
    val arquivo = File("funcionarios.txt")
    if (!arquivo.exists()) {
        arquivo.writeText(
            """
            Ana;3500.0
            Bruno;2800.0
            Carla;4200.0
            Diego;3100.0
            """.trimIndent() + System.lineSeparator()
        )
    }

    val funcionarios = arquivo.readLines()
        .filter { it.isNotBlank() }
        .mapNotNull { linha ->
            val partes = linha.split(";")
            val nome = partes.getOrNull(0)?.trim()
            val salario = partes.getOrNull(1)?.trim()?.toDoubleOrNull()
            if (!nome.isNullOrEmpty() && salario != null) Funcionario(nome, salario) else null
        }

    if (funcionarios.isEmpty()) {
        println("Nenhum funcionário válido encontrado.")
        return
    }

    val mediaSalarial = funcionarios.map { it.salario }.average()
    println("Média salarial: R$ %.2f".format(mediaSalarial))
    println("Funcionários acima da média:")

    funcionarios
        .filter { it.salario > mediaSalarial }
        .forEach { println("- ${it.nome}") }
}