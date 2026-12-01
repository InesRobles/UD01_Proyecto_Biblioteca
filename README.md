# UD01_Proyecto_Biblioteca

Aplicación de consola desarrollada en **Kotlin** que permite gestionar una pequeña biblioteca: registrar libros y usuarios, realizar y devolver préstamos, consultar los préstamos activos y buscar libros por título o autor.

---

## ✨ Funcionalidades

| Opción | Descripción |
|:------:|-------------|
| `1` | **Registrar un libro**: ID único, título y autor. |
| `2` | **Registrar usuario**: ID, nombre y apellidos. |
| `3` | **Listar libros** registrados. |
| `4` | **Listar usuarios** registrados. |
| `5` | **Realizar préstamo**: asocia un libro disponible a un usuario con una fecha. |
| `6` | **Devolver libro**: marca el préstamo como devuelto y libera el libro. |
| `7` | **Consultar préstamos activos**: muestra libro, usuario y fecha de cada préstamo pendiente. |
| `8` | **Buscar libro** por texto (título o autor, sin distinguir mayúsculas/minúsculas). |
| `0` | **Salir** del programa. |

### Validaciones incluidas

- Control de entradas no numéricas en el menú y en los campos de ID.
- No se permiten IDs de libro duplicados.
- Título, autor, nombre, apellidos y fecha no pueden estar vacíos.
- Un libro ya prestado no se puede volver a prestar.
- No se puede prestar si no hay al menos un libro y un usuario registrados.
- No se puede devolver un libro que no está prestado o que no existe.

---

## 🗂️ Estructura del proyecto

```
UD01_Proyecto_Biblioteca_InesRobles/
├── src/
│   ├── Main.kt              # Punto de entrada de la aplicación
│   ├── Funciones.kt         # Menú principal y lógica de cada opción
│   ├── modelos/
│   │   ├── Libro.kt         # data class Libro
│   │   ├── Usuario.kt       # data class Usuario
│   │   └── Prestamo.kt      # data class Prestamo
│   └── logica/
│       └── Biblioteca.kt    # Paquete reservado para la lógica de negocio
├── out/                     # Archivos compilados (generados por el IDE)
├── .idea/                   # Configuración de IntelliJ IDEA
└── UD01_Proyecto_Biblioteca_InesRobles.iml
```

### Modelos de datos

```kotlin
data class Libro(val id: Int, val titulo: String, val autor: String, var disponible: Boolean = true)
data class Usuario(val id: Int, val nombre: String, val apellidos: String)
data class Prestamo(val idLibro: Int, val idUsuario: Int, val fechaPrestamo: String, var devuelto: Boolean = false)
```

---

## ⚙️ Requisitos

- **JDK 17** o superior (recomendado).
- **Kotlin** (incluido en el plugin de IntelliJ IDEA).
- **IntelliJ IDEA** (Community o Ultimate).

---

## ▶️ Cómo ejecutarlo

### Desde IntelliJ IDEA

1. Clona o descomprime el proyecto.
2. Abre la carpeta `UD01_Proyecto_Biblioteca_InesRobles` con **File → Open**.
3. Abre `src/Main.kt`.
4. Pulsa el botón ▶️ junto a `fun main()` o usa `Shift + F10`.

### Desde la línea de comandos

```bash
# Compilar
kotlinc src/Main.kt src/Funciones.kt src/modelos/*.kt src/logica/*.kt -include-runtime -d biblioteca.jar

# Ejecutar
java -jar biblioteca.jar
```

---

## 💻 Ejemplo de uso

```
===== SISTEMA DE BIBLIOTECA =====
0. Salir
1. Registrar un libro
2. Registrar usuario
3. Listar libros
4. Listar usuarios
5. Realizar préstamo
6. Devolver libro
7. Consultar préstamos activos
8. Buscar libro
Seleccione una opción:
```

Flujo típico:

1. Registrar uno o varios libros (opción `1`) y usuarios (opción `2`).
2. Realizar un préstamo indicando ID de libro, ID de usuario y fecha en formato `dd/mm/aaaa` (opción `5`).
3. Consultar los préstamos activos (opción `7`).
4. Devolver el libro cuando corresponda (opción `6`).

---

## 🧱 Fases de desarrollo

- **Fase 3** – Menú principal
- **Fase 4** – Registro de libros
- **Fase 5** – Registro de usuarios
- **Fase 6** – Listado de libros y usuarios
- **Fase 7** – Realización de préstamos
- **Fase 8** – Devolución de libros
- **Fase 9** – Consulta de préstamos activos
- **Fase 10** – Búsqueda de libros
---

## 👩‍💻 Autora

**Inés Robles** – Proyecto de la unidad didáctica UD01.
