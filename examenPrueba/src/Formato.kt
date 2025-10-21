class Zip: Comprimir {
    override fun Comprimir(formato :String): String{
        val f = formato + " [ZIP]"
        return f
    }
}

class RAR: Comprimir {
    override fun Comprimir(formato :String): String{
        val f = formato + " [RAR]"
        return f
    }
}