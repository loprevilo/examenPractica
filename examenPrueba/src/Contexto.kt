class Contexto(private var comprimir :Comprimir) {
    fun setFormato(formato : Comprimir){
        this.comprimir = formato
    }

    fun formato(f: String): String {
        return comprimir.Comprimir(f)
    }
}