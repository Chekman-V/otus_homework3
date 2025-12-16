fun post (obj :Methods.() -> Unit){
    println("method: post")
    val request = Methods()
    request.obj()
}
fun gett (obj :Methods.() -> Unit){
    println("method: get")
    val request = Methods()
    request.obj()
}
fun put (obj :Methods.() -> Unit){
    println("method: put")
    val request = Methods()
    request.obj()
}
fun delete (obj :Methods.() -> Unit){
    println("method: delete")
    val request = Methods()
    request.obj()
}

class Methods {
    fun url(text: String){
        println("url: $text")
    }
    fun header(obj :Header.() -> Unit){
        println("headers:")
        val parameter = Header()
        parameter.obj()

    }
    fun body(text: String){
        println("body: $text")
    }
}
