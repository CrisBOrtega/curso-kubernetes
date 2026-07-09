package org.aguzman.springcloud.mscv.usuarios.clients

import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable

@FeignClient(name = "mscv-cursos", url = "localhost:8002")
interface CursoClientRest {

    @DeleteMapping("eliminar-usuario/{id}")
    fun eliminarCursoUsuarioPorId(@PathVariable id: Long)


}