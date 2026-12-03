import java.io.File

fun main() {
    val eventos = arrayOf(
        "Sistema iniciado",
        "Usuário logado",
        "Backup concluído",
        "Sistema encerrado"
    )

    val arquivoLog = File("sistema.log")
    for (evento in eventos) {
        arquivoLog.appendText("$evento${System.lineSeparator()}")
    }

    println("Eventos registrados em sistema.log.")
}