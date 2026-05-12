## Capa de Presentación: REST Controller

El controlador expone nuestra lógica de negocio a través de una API REST. Al utilizar Kotlin, podemos aprovechar las *Scope Functions* (`let`) y el operador Elvis (`?:`) para manejar las respuestas HTTP y los valores nulos (`Usuario?`) de forma elegante y declarativa, eliminando por completo los bloques `if-else`.

```kotlin
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/usuarios")
class UsuarioController(
    private val usuarioService: UsuarioService
) {

    // 1. CREATE (POST)
    @PostMapping
    fun crear(@RequestBody usuario: Usuario): ResponseEntity<Usuario> {
        val nuevoUsuario = usuarioService.guardar(usuario)
        // Retornamos 201 Created cuando se inserta un nuevo recurso
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario)
    }

    // 2. READ ALL (GET)
    @GetMapping
    fun listarTodos(): ResponseEntity<List<Usuario>> {
        // Retornamos 200 OK con la lista de usuarios
        return ResponseEntity.ok(usuarioService.listarTodos())
    }

    // 3. READ BY ID (GET)
    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): ResponseEntity<Usuario> {
        // Si buscarPorId retorna un usuario, entra al "let" y retorna 200 OK.
        // Si retorna null, salta al operador Elvis "?:" y retorna 404 Not Found.
        return usuarioService.buscarPorId(id)
            ?.let { usuarioEncontrado -> ResponseEntity.ok(usuarioEncontrado) }
            ?: ResponseEntity.notFound().build()
    }

    // 4. UPDATE (PUT)
    @PutMapping("/{id}")
    fun actualizar(@PathVariable id: Long, @RequestBody usuarioActualizado: Usuario): ResponseEntity<Usuario> {
        return usuarioService.buscarPorId(id)?.let { usuarioExistente ->
            // Actualizamos solo los campos permitidos, manteniendo el ID original
            usuarioExistente.username = usuarioActualizado.username
            usuarioExistente.email = usuarioActualizado.email
            usuarioExistente.password = usuarioActualizado.password
            
            val usuarioGuardado = usuarioService.guardar(usuarioExistente)
            ResponseEntity.ok(usuarioGuardado)
        } ?: ResponseEntity.notFound().build()
    }

    // 5. DELETE (DELETE)
    @DeleteMapping("/{id}")
    fun eliminar(@PathVariable id: Long): ResponseEntity<Void> {
        return usuarioService.buscarPorId(id)?.let {
            usuarioService.eliminar(id)
            // Retornamos 204 No Content para indicar que se borró con éxito y no hay cuerpo en la respuesta
            ResponseEntity.noContent().build<Void>()
        } ?: ResponseEntity.notFound().build()
    }
}