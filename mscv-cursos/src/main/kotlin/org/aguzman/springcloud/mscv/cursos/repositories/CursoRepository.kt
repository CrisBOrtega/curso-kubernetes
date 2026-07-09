package org.aguzman.springcloud.mscv.cursos.repositories

import org.aguzman.springcloud.mscv.cursos.entity.Curso
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface CursoRepository: CrudRepository<Curso, Long> {

    @Modifying
    @Query("delete from CursoUsuario cu where cu.usuarioId=?1")
    fun eliminarCursoUsuarioPorId(id: Long)
}