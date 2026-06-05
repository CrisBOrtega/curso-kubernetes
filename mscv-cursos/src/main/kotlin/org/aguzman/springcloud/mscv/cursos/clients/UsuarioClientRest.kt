package org.aguzman.springcloud.mscv.cursos.clients

import org.aguzman.springcloud.mscv.cursos.entity.Usuario
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody


@FeignClient(name = "mscv-usuarios" , url = "localhost:8001")
interface UsuarioClientRest {

    @GetMapping("/{id}")
    fun detalle(@PathVariable id: Long): Usuario?

    @PostMapping
    fun crear(@RequestBody usuario: Usuario): Usuario
}