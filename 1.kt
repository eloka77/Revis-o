import java.io.File

fun main() {
    print("Escreva uma frase sobre o seu dia: ")
    val frase = readln()

    val arquivo = File("diario.txt")
    arquivo.writeText(frase + System.lineSeparator())

    println("\nConteúdo gravado em diario.txt:")
    println(arquivo.readText())
}