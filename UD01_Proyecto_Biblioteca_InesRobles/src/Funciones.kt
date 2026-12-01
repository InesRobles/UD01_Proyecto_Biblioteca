import modelos.*
import modelos.Libro
import java.util.Scanner

class Funciones {
    private val scan = Scanner(System.`in`)
    var libros = mutableListOf<Libro>()
    var usuarios = mutableListOf<Usuario>()
    var prestamos= mutableListOf<Prestamo>()
    fun iniciar() {
        var opcion: Int
        do {
            mostrarMenu()
            // Depuración
            if (!scan.hasNextInt()) {
                println("Opción no válida, introduce un número.")
                scan.next()
                opcion = 0
                continue
            }
            opcion =scan.nextInt()
            when (opcion) {
                1 -> {
                    registroLibros()
                }
                
                2 -> {
                    registroUsuario()
                }

                3 -> {
                    listarLibros(libros)

                }

                4 -> {
                    listarUsuarios(usuarios)
                }

                5 -> {
                    realizarPrestamo(libros, usuarios, prestamos)
                }

                6 -> {
                    devolverLibro(libros, prestamos)

                }

                7 -> {
                    consultarPrestamosActivos(libros, usuarios, prestamos)
                }

                8 -> {
                    buscarLibro(libros)
                }

                0 -> {
                    println("Saliendo del programa. ¡Hasta pronto!")

                }

                else -> {
                    println("Opción no válida")
                }
            }
        } while (opcion != 0)
    }

    //FASE 3. Menú principal
    private fun mostrarMenu() {
        println("\n===== SISTEMA DE BIBLIOTECA =====")
        println("0. Salir")
        println("1. Registrar un libro")
        println("2. Registrar usuario")
        println("3. Listar libros")
        println("4. Listar usuarios")
        println("5. Realizar préstamo")
        println("6. Devolver libro")
        println("7. Consultar préstamos activos")
        println("8. Buscar libro")
        print("Seleccione una opción: ")
    }

    //FASE 4. Registro de libros
    private fun registroLibros() {
        var idUserValido =false
        //Añadimos el id
        var id =0
        while (!idUserValido){
            println("Introduce el identificador del libro (ID): ")
            if (!scan.hasNextInt()){
                println("Opción no válida, introduce un ID correcto (solo números).")
                scan.next()
                continue
            }
            id =scan.nextInt()
            if (libros.any { it.id == id }){
                println("Error, ya existe un libro con ese identificador. Pruebe con otro.")
            } else {
                idUserValido= true
            }
        }
        var idValido=false
        while (!idValido){
            println("Introduce el identificador del libro (ID): ")
            if (!scan.hasNextInt()){
                println("Opción no válida, introduce un ID correcto (solo números).")
                scan.next()
                continue
            }
            id =scan.nextInt()
            if (libros.any { it.id == id }){
                println("Error, ya existe un libro con ese identificador. Pruebe con otro.")
            } else {
                idValido= true
            }
        }
        //Añadimos el titulo
        var titulo: String
        while (true){
            println("Introduce el título del libro: ")
            titulo =readln().trim()
            if (titulo.isBlank()){
                println("Error: El título no puede estar vacío.")
            } else {
                break
            }
        }
        //Añadimos al autor
        var autor: String
        while (true) {
            println("Introduce el autor del libro: ")
            autor = readln().trim()
            if (autor.isBlank()){
                println("Error: El autor no puede estar vacío.")
            } else {
                break
            }
        }
        val nuevoLibro =Libro(id = id, titulo = titulo, autor = autor)
        libros.add(nuevoLibro)
        println("Libro añadido con exito: ${libros.last()}")
    }

    //FASE 5. Registro de usuario
    private fun registroUsuario() {
        var idValido =false
        //Añadimos el id
        var id =0
        while (!idValido){
            println("Introduzca su identificador (ID): ")
            if (!scan.hasNextInt()) {
                println("Opción no válida, introduce un ID correcto (solo números).")
                scan.next()
                continue
            }
            id = scan.nextInt()
            if (libros.any { it.id == id }){
                println("Error, ya existe un usuario con ese identificador. Pruebe con otro.")
            } else{
                idValido= true
            }
        }
        //Añadimos el nombre
        var nombre: String
        while (true) {
            println("Introduzca su nombre: ")
            nombre = readln().trim()
            if (nombre.isBlank()){
                println("Error: Debe escribir su nombre.")
            } else {
                break
            }
        }
        //Añadimos los apellidos
        var apellidos: String
        while (true){
            println("Introduzca sus apellidos: ")
            apellidos = readln().trim()
            if (apellidos.isBlank()) {
                println("Error: Debe escribir sus apellidos.")
            } else {
                break
            }
        }
        val nuevoUsuario =Usuario(id = id, nombre = nombre, apellidos = apellidos)
        usuarios.add(nuevoUsuario)
        println("Usuario añadido con exito: ${usuarios.last()}")
    }

//FASE 6. Listar libros y usuarios
private fun listarLibros(libros: List<Libro>){
    var valido=false
    while(!valido){
        if (libros.isEmpty()) {
            println("Primero tienes que introducir los libros.")
            valido= false
        }
        valido=true
    }
    println("Lista de libros:")
    libros.chunked(10).forEach {
        println(it.joinToString(" "))
    }
}
    private fun listarUsuarios(usuarios: List<Usuario>) {
        var valido=false
        while(!valido) {
            if (libros.isEmpty()) {
                println("Primero tienes que introducir los usuarios.")
                valido= false
            }
            valido= true
        }
        println("Lista de Usuarios:")
        usuarios.chunked(10).forEach {
            println(it.joinToString(" "))
        }
    }

    //FASE 7. Realización de préstamo
    private fun realizarPrestamo(libros: MutableList<Libro>, usuarios: List<Usuario>, prestamos: MutableList<Prestamo>) {
        //depuración por si no hubiera ningún libro o ningún usuario
        if (libros.isEmpty() || usuarios.isEmpty()) {
            println("Primero tienes que registrar al menos un libro y un usuario.")
            return
        }
        //Pedimos el id del libro
        var idLibro = 0
        var libroValido = false
        while (!libroValido) {
            println("Introduce el identificador del libro (ID): ")
            if (!scan.hasNextInt()) {
                println("Opción no válida, introduce un ID correcto (solo números).")
                scan.next()
                continue
            }
            idLibro = scan.nextInt()
            scan.nextLine()
            val libro = libros.find { it.id == idLibro }
            //depuración por si no hubiera ningún libro con el id introducido
            if (libro == null) {
                println("Error: no existe ningún libro con ese identificador.")
            } else if (!libro.disponible) {
                println("Error: el libro ya está prestado.")
            } else {
                libroValido = true
            }
        }
        //Pedimos el id del usuario
        var idUsuario = 0
        var usuarioValido = false
        while (!usuarioValido) {
            println("Introduce el identificador del usuario (ID): ")
            if (!scan.hasNextInt()) {
                println("Opción no válida, introduce un ID correcto (solo números).")
                scan.next()
                continue
            }
            idUsuario = scan.nextInt()
            scan.nextLine()
            //Depuración por si no existiera ningún user con el id introducido
            if (usuarios.none { it.id == idUsuario }) {
                println("Error: no existe ningún usuario con ese identificador.")
            } else {
                usuarioValido = true
            }
        }
        //Pedimos la fecha
        var fecha: String
        while (true) {
            println("Introduce la fecha del préstamo (dd/mm/aaaa): ")
            fecha = scan.nextLine().trim()
            if (fecha.isBlank()) {
                println("Error: La fecha no puede estar vacía.")
            } else {
                break
            }
        }
        //Registramos el préstamo
        libros.first { it.id == idLibro }.disponible = false
        prestamos.add(Prestamo(idLibro = idLibro, idUsuario = idUsuario, fechaPrestamo = fecha))
        println("Préstamo registrado correctamente.")
    }

    //FASE 8. Devolución de libros
    private fun devolverLibro(libros: MutableList<Libro>, prestamos: MutableList<Prestamo>) {
        //Depuración por si no hay ningún préstamo activo
        if (prestamos.none { !it.devuelto }) {
            println("No hay préstamos activos.")
            return
        }
        var idLibro = 0
        var idValido = false
        while (!idValido) {
            println("Introduce el identificador del libro que quiera devolver (ID): ")
            if (!scan.hasNextInt()) {
                println("Opción no válida, introduce un ID correcto (solo números).")
                scan.next()
                continue
            }
            idLibro =scan.nextInt()
            scan.nextLine()
            val libro =libros.find { it.id == idLibro }
            //depuración por si no existiera el libro, no se hubiera prestado o no existiera un préstamo activo
            if (libro == null) {
                println("Error: no existe ningún libro con ese identificador.")
            } else if (libro.disponible) {
                println("Error: ese libro no está prestado.")
            } else if (prestamos.none { it.idLibro == idLibro && !it.devuelto }) {
                println("Error: no existe un préstamo activo para ese libro.")
            } else {
                idValido = true
            }
        }
        libros.first { it.id ==idLibro }.disponible = true
        prestamos.first { it.idLibro ==idLibro && !it.devuelto }.devuelto = true
        println("Libro devuelto correctamente.")
    }

    //FASE 9. Consulta de préstamos activos
    private fun consultarPrestamosActivos(libros: List<Libro>, usuarios: List<Usuario>, prestamos: List<Prestamo>) {
        //Depuración por si no hubiera ningún prestamo activo
        val activos = prestamos.filter { !it.devuelto }
        if (activos.isEmpty()) {
            println("No hay préstamos activos.")
            return
        }
        println("Préstamos activos:")
        activos.forEach { prestamo ->
            val libro =libros.find {
                it.id == prestamo.idLibro
            }
            val usuario =usuarios.find {
                it.id == prestamo.idUsuario
            }
            println("Libro: ${libro?.titulo}")
            println("Usuario: ${usuario?.nombre} ${usuario?.apellidos}")
            println("Fecha préstamo: ${prestamo.fechaPrestamo}")
            println()
        }
    }

    //FASE 10. Búsqueda de libros
    private fun buscarLibro(libros: List<Libro>) {
        println("Introduce texto a buscar: ")
        val texto = scan.nextLine().trim()
        val encontrados = libros.filter {
            it.titulo.contains(texto, ignoreCase = true) || it.autor.contains(texto, ignoreCase = true)
        }
        if (texto.isBlank() || encontrados.isEmpty()) {
            println("No se han encontrado libros con ese criterio.")
            return
        }
        println("Libros encontrados:")
        encontrados.forEach {
            val estado = if (it.disponible) "Disponible" else "Prestado"
            println("${it.id} - ${it.titulo} (${it.autor}) -> $estado")
        }
    }
}