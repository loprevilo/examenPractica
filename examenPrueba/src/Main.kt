
fun main(){
    var formato: String = "Archivo"
    formato = Contexto(Zip())
    println("En zip: ${formato}")
    formato = Contexto(RAR())
    println("En rar: ${formato}")
}