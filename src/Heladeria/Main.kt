package heladeria

class HeladoDulce(
    sabor: String,
    precio: Double,
    private var intensidad: String = "Media"
) : Helado(sabor, precio), EfectoEmocional, Preparable {

    override val efecto = "Alegría"

    var popularidad: Int = 5
        set(value) {
            field = when {
                value < 1 -> 1
                value > 10 -> 10
                else -> value
            }
        }

    // Constructor secundario
    constructor(sabor: String) : this(sabor, 2.50, "Media")

    override fun provocarEmocion() {
        println("¡El helado de $sabor genera $efecto!")
    }

    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Efecto: $efecto")
        println("Intensidad: $intensidad")
        println("Popularidad: $popularidad/10")
    }

    override fun afectarEstado(persona: String) {
        println("$persona se siente feliz después de comer helado de $sabor")
    }

    override fun mostrarEfecto() {
        println("Efecto emocional: $efecto (Intensidad: $intensidad)")
    }

    override fun preparar() {
        println("Preparando helado dulce de $sabor con ingredientes especiales...")
    }

    override fun tiempoPreparacion(): Int = 15 // minutos
}

// Subclase - Helado Amargo
class HeladoAmargo(
    sabor: String,
    precio: Double,
    var esParaAdultos: Boolean = true
) : Helado(sabor, precio), EfectoEmocional, Preparable {

    override val efecto = "Nostalgia"

    val recomendadoPara: String
        get() = if (esParaAdultos) "Adultos" else "Todos"

    override fun provocarEmocion() {
        println("El helado de $sabor provoca $efecto...")
    }

    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Efecto: $efecto")
        println("Recomendado para: $recomendadoPara")
    }

    override fun afectarEstado(persona: String) {
        println("$persona reflexiona sobre la vida al comer helado de $sabor")
    }

    override fun mostrarEfecto() {
        println("Efecto emocional: $efecto (Solo para $recomendadoPara)")
    }

    override fun preparar() {
        println("Preparando helado amargo de $sabor con proceso especial...")
    }

    override fun tiempoPreparacion(): Int = 25 // minutos
}

class HeladoRefrescante(
    sabor: String,
    precio: Double,
    var temperatura: Double = -5.0
) : Helado(sabor, precio), EfectoEmocional, Preparable {

    override val efecto = "Energía"

    override fun provocarEmocion() {
        println("¡El helado de $sabor da mucha $efecto!")
    }

    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Efecto: $efecto")
        println("Temperatura: ${temperatura}°C")
    }

    override fun afectarEstado(persona: String) {
        println("$persona se siente renovado y con energía tras el helado de $sabor")
    }

    override fun mostrarEfecto() {
        println("Efecto emocional: $efecto (Muy refrescante a ${temperatura}°C)")
    }

    override fun preparar() {
        println("Preparando helado refrescante de $sabor a baja temperatura...")
    }

    override fun tiempoPreparacion(): Int = 10 // minutos

    fun enfriar() {
        temperatura -= 1.0
        println("Helado más frío: ${temperatura}°C")
    }
}

fun probarHelados() {
    println("=== PROBANDO HELADOS Y SUS EFECTOS ===")

    // Crear diferentes helados
    val helado1 = HeladoDulce("Chocolate", 4.00, "Alta")
    val helado2 = HeladoDulce("Vainilla") // Constructor secundario
    val helado3 = HeladoAmargo("Café", 5.50, true)
    val helado4 = HeladoRefrescante("Limón", 3.00, -6.0)

    val helados = listOf(helado1, helado2, helado3, helado4)

    helados.forEach { helado ->
        println("\n" + "=".repeat(40))
        helado.mostrarInfo()
        helado.provocarEmocion()
        if (helado is EfectoEmocional) {
            helado.mostrarEfecto()
            helado.afectarEstado("María")
        }
        if (helado is Preparable) {
            helado.preparar()
            println("Tiempo de preparación: ${helado.tiempoPreparacion()} minutos")
        }
    }

    println("\n=== FUNCIONALIDADES ESPECÍFICAS ===")

    helado1.popularidad = 15 // Se limitará a 10
    println("Popularidad del chocolate: ${helado1.popularidad}")

    helado4.enfriar()

    helado1.popularidad = -5 // Se convertirá a 1
    println("Popularidad tras valor negativo: ${helado1.popularidad}")
}
fun main() {
    println("HELADOS")
    println("Cada helado provoca diferentes emociones\n")
    probarHelados()
}