import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.collections.get

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


val user = mutableMapOf(
    "50054894875" to "Angelo",
    "44539498800" to "Nicolas"
)

val user2 = mutableMapOf(
    "Angelo" to mutableListOf("Os mete bala","Comum"),
    "Nicolas" to mutableListOf("mira murcha","Passe Premium")
)

val dadosUser = mutableMapOf(
    "Angelo" to mutableListOf("1212","37","Ouro 2","1700.00"),
    "Nicolas" to mutableListOf("1313","126","Platina 3","750.00")
)

fun exibirLogin(){
    println("VALORANT")
    println("---------")
    println("Logue com sua conta")
    println("Digite seu CPF: ")


}
// retorna nome chave


fun UserName(cpf: String): String?{


    val nome = user.get(cpf)

    return nome
}


fun exibirUser(nome: String): String{



    val v1 = user2.get(nome)?.get(0)
    val v2 = user2.get(nome)?.get(1)

    val formataData = DateTimeFormatter.ofPattern("dd 'de' MMMM")
    val data = LocalDateTime.now()

    val Texto = """
        =====================
        Data do acesso: ${formataData.format(data)}
        
        Seja bem vindo: $nome
        Sua equipe é: $v1
        o Status da sua conta é: $v2
    """.trimIndent()

    return Texto

}


fun detalhesUser(nome: String): String{

    val texto = """
        DETALHES DA SUA CONTA
        ====================
        Iduser: ${dadosUser.get(nome)?.get(0)}
        Nivel: ${dadosUser.get(nome)?.get(1)}
        Elo: ${dadosUser.get(nome)?.get(2)}
        Vpoints: ${dadosUser.get(nome)?.get(3)}
        
        
    """.trimIndent()

    return texto
}
fun saldoConvertido(nome: String): Float{
    val valor = dadosUser.get(nome)?.get(3)
    val valorConvertido = valor?.toFloatOrNull()?: 0.00f
    return valorConvertido
}

fun valorSkinConvertido(valor: String): Float?{
    val valorConvertido = valor.toFloat()
    return valorConvertido
}

fun calc(
    no1: Float,
    no2: Float,
    op: (Float, Float) ->Float
) : Float {
    return op(no1, no2)
}
fun resultadocalc(nome1: String, nome2: String): Float{

    var resultado = 0.00f


    resultado = calc(saldoConvertido(nome1),valorSkinConvertido(nome2) ?: 0f){ v1, v2 -> v1 - v2 }

    return resultado
}

fun main() {

//// --------------------------------------------------------------
//    val formataData = DateTimeFormatter.ofPattern("dd 'de' MMMM")
//    val data = LocalDateTime.now()
//    println(formataData.format(data))
//    println("--------------------------------------------------------------")
//// --------------------------------------------------------------
    exibirLogin()
    val cpf = readLine() ?: ""
    val nome = (UserName(cpf)) ?: ""

    println(exibirUser(nome))
    println(detalhesUser(nome))
    println("Qual o valor da skin que deseja comprar?")
    val valorSkin = readLine()?: ""
    valorSkinConvertido(valorSkin)
    println(nome)
    println(resultadocalc(nome, valorSkin))


// --------------------------------------------------------------

//    exibirUser(cpf)
////    println("Seja bem vindo " + User.get(cpf))
//    println("====================================")
////    val acessarDados = User.get(cpf)
//
//
//
//    println("Agencia: "+dadosUser.get(acessarDados)?.get(0)
//            +", Saldo: " + dadosUser.get(acessarDados)?.get(1)
//            +", Fatura em aberto: " + dadosUser.get(acessarDados)?.get(2)
//            +", Status: " + dadosUser.get(acessarDados)?.get(3)
//    )
////    println("====================================")

}