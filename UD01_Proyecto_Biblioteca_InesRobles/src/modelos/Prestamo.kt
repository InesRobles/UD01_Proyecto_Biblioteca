package modelos
data class Prestamo(
    val idLibro: Int,
    val idUsuario: Int,
    val fechaPrestamo: String,
    var devuelto: Boolean = false
)
