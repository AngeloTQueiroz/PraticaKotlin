import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.collections.get

val skinsTbl = mutableMapOf(
    "1" to mutableListOf("vandal top","1000.50"),
    "2" to mutableListOf("marshal top","1240.50"),
    "3" to mutableListOf("sheriff top","1755.08"),
    "4" to mutableListOf("guardian top","500.70"),
    "5" to mutableListOf("classic top","0.50")

)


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

// inicio das funcoes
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

    var valor = skinsTbl.get(valor)?.get(1)
    val valorConvertido = valor?.toFloat()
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

fun positivoOunegativo(n: Int) : String{
    var resultado = ""
    if(n>0){
        resultado = "positivo"
    }
    else if(n<0){
        resultado = "negativo"
    }
    else   resultado = "é 0"

    return resultado
}

fun tblSkinss(){
    println("DIGITE O ID DA ARMA QUE DESEJA:")
    for (i in 0 until 5){

        var iAux = i + 1
        var aux = iAux.toString()

        print(   " ID: $iAux| ")
        print(   " Modelo: ${skinsTbl.get(aux)?.get(0)}| ")
        println(   "Valor: ${skinsTbl.get(aux)?.get(1)}")

    }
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
    tblSkinss()
    val idSkin = readLine()?: ""
    println("cobrando " + valorSkinConvertido(idSkin))
    println("Seu saldo agora é: " + resultadocalc(nome, idSkin))
    println("ele esta: " + positivoOunegativo(resultadocalc(nome, idSkin).toInt()))

    println("==========fim======")




//    println("digite um numero:")
//    var n  = readLine()?.toInt()?:0
//
//    println(positivoOunegativo(n))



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