package modelos
data class Libro(
    val id: Int,
    val titulo: String,
    val autor: String,
    var disponible: Boolean = true
)
