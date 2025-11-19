fun main(){
    //Gloassário (var, val, fun, class, double, string, int, false, true)

    //Var é uma variável Mutável
    //Val é uma variável Imutável

    val price = 1.799
    var product = "RTX3060"
    var age = 29

    println(price)
    println(product)
    println(age)

    val preco = 54.90 // Tipo Inferido

    //Tipos primitivos

    //Espaços de memória em Tipos primitivos 1234345667878901202929

    //Numeros
    val byte: Byte = 8 //8-bit
    val short: Short = 16 //16-bit
    val age: Int = 31 // 32-bit (99% do tempo)
    val long: Long = 192 // 64-bit

    val desconto: Float = 30.90f//32-bit
    val price: Double = 31.90//64-bit ponto flutuante (floating point)


    //Texto
    val product: String = "RTX3060"

    //Booleano
    val boolean = false //1byte (8bytes)
    println(boolean::class)

    //padraoCamelCase
    val mediaDePreco = 22.4
    println(mediaDePreco::class)

    val resposta = mediaDePreco.toString()
    println(resposta::class)


}