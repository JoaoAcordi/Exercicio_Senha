data class Requisito(
    val mensagemErro: String,
    val validacao: (String) -> Boolean
)

fun main() {
    println("-------------------------------- Validação de senha --------------------------------")

    val requisitos = listOf(
        Requisito(
            mensagemErro = "A senha deve ter pelo menos 8 caracteres",
            validacao = { senha -> senha.length >= 8 }
        ),
        Requisito(
            mensagemErro = "A senha deve ter pelo menos uma letra maiúscula",
            validacao = { senha -> senha.any { it.isUpperCase() } }
        ),
        Requisito(
            mensagemErro = "A senha deve ter pelo menos uma letra minúscula",
            validacao = { senha -> senha.any { it.isLowerCase() } }
        ),
        Requisito(
            mensagemErro = "A senha deve ter pelo menos um emoji",
            validacao = { senha -> Regex("[\uD83C-\uDBFF\uDC00-\uDFFF]").containsMatchIn(senha) }
        ),
        Requisito(
            mensagemErro = "A senha deve conter a palavra 'SATC'",
            validacao = { senha -> senha.contains("SATC") }
        )
    )

    var senhaValida: Boolean

    do {
        println("Digite sua senha:")
        val senha = readLine() ?: ""

        senhaValida = true

        for (r in requisitos) {
            if (!r.validacao(senha)) {
                println(r.mensagemErro)
                senhaValida = false
                break
            }
        }

        if (senhaValida) {
            println("Senha válida!")
        }

    } while (!senhaValida)
}