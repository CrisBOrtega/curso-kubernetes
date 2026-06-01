package org.aguzman.springcloud.mscv.cursos.controllers

import jakarta.validation.Valid
import org.aguzman.springcloud.mscv.cursos.entity.Curso
import org.aguzman.springcloud.mscv.cursos.services.ICursoService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.BindingResult
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/curso")
class CursoController (
    private val service: ICursoService
){


    @PostMapping
    fun crear(@Valid @RequestBody curso: Curso, result: BindingResult) : ResponseEntity<Any> {
        if(result.hasErrors()){
            var errores = result.fieldErrors.associate{ err-> err.field to "El campo ${err.field} ${err.defaultMessage}" }
            return ResponseEntity.badRequest().body(errores)

        }
        val nuevoCurso = service.save(curso)
        return ResponseEntity(nuevoCurso, HttpStatus.CREATED)
    }

    // 2. READ ALL (GET)
    @GetMapping
    fun listar(): ResponseEntity<List<Curso>> {
        return ResponseEntity.ok(service.findAll())
    }

    // 3. READ BY ID (GET)
    @GetMapping("/{id}")
    fun buscar(@PathVariable id: Long): ResponseEntity<Curso> {
        // Si buscarPorId retorna un usuario, entra al "let" y retorna 200 OK.
        // Si retorna null, salta al operador Elvis "?:" y retorna 404 Not Found.
        return service.existsById(id)
            ?.let { cursoEncontrado -> ResponseEntity.ok(cursoEncontrado) }
            ?: ResponseEntity.notFound().build()
    }

    // 5. DELETE (DELETE)
    @DeleteMapping("/{id}")
    fun eliminar(@PathVariable id: Long): ResponseEntity<Void> {
        return service.existsById(id)
            ?.let { service.delete( id  )
                // Retornamos 204 No Content para indicar que se borró con éxito y no hay cuerpo en la respuesta
                ResponseEntity.noContent().build<Void>()
            } ?: ResponseEntity.notFound().build()
    }



}