package org.aguzman.springcloud.mscv.usuarios.controllers

import jakarta.validation.Valid
import org.aguzman.springcloud.mscv.usuarios.models.entity.Usuario
import org.aguzman.springcloud.mscv.usuarios.services.UsuarioService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.BindingResult
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.Collections

@RestController
@RequestMapping("/api/usuarios")
class UsuarioController (
    private val service: UsuarioService
){

    // 1. CREATE (POST)
    @PostMapping
    fun crear(@Valid @RequestBody usuario: Usuario, result: BindingResult) : ResponseEntity<Any> {



        if(result.hasErrors()){
            var errores = result.fieldErrors.associate{ err-> err.field to "El campo ${err.field} ${err.defaultMessage}" }
            return ResponseEntity.badRequest().body(errores)

        }

        if(!usuario.email.isEmpty() &&  service.porEmail(usuario.email)!= null){
            return ResponseEntity.badRequest().body(Collections.
            singletonMap("mensaje","YA esxiste un usario con ese email")
            )
        }
        val nuevoUsuario = service.guardar(usuario)
        return ResponseEntity(nuevoUsuario, HttpStatus.CREATED)
    }

    // 2. READ ALL (GET)
    @GetMapping
    fun listar(): ResponseEntity<List<Usuario>> {
        return ResponseEntity.ok(service.listarTodos())
    }

    // 3. READ BY ID (GET)
    @GetMapping("/{id}")
    fun buscar(@PathVariable id: Long): ResponseEntity<Usuario> {
        // Si buscarPorId retorna un usuario, entra al "let" y retorna 200 OK.
        // Si retorna null, salta al operador Elvis "?:" y retorna 404 Not Found.
        return service.buscarPorId(id)
            ?.let { usuarioEncontrado -> ResponseEntity.ok(usuarioEncontrado) }
            ?: ResponseEntity.notFound().build()
    }

    // 5. DELETE (DELETE)
    @DeleteMapping("/{id}")
    fun eliminar(@PathVariable id: Long): ResponseEntity<Void> {
        return service.buscarPorId(id)
            ?.let { service.eliminar( id  )
                // Retornamos 204 No Content para indicar que se borró con éxito y no hay cuerpo en la respuesta
                    ResponseEntity.noContent().build<Void>()
            } ?: ResponseEntity.notFound().build()
    }

    // 6. BUSCAR POR IDS DE USUARIOS
    @GetMapping("/usuarios-por-curso")
    fun listarAlumnosPorCurso(@RequestParam ids: List<Long>): ResponseEntity<Any> {
        return ResponseEntity.ok(service.listarPorIds(ids))
    }






}