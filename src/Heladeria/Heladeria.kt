package heladeria

// Interfaces
interface EfectoEmocional {
    fun afectarEstado(persona: String)
    fun mostrarEfecto()
}

interface Preparable {
    fun preparar()
    fun tiempoPreparacion(): Int // en minutos
}

abstract class Helado(
    open var sabor: String,
    open var precio: Double
) {
    abstract val efecto: String

    val categoria: String
        get() = if (precio <= 3.0) "Económico" else "Premium"

    abstract fun provocarEmocion()

    open fun mostrarInfo() {
        println("Helado: $sabor")
        println("Precio: $${precio}")
        println("Categoría: $categoria")
    }

    init {
        println("Creando helado de $sabor...")
    }
}