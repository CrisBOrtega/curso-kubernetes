package org.aguzman.springcloud.mscv.cursos.repositories

import org.aguzman.springcloud.mscv.cursos.entity.Curso
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface CursoRepository: CrudRepository<Curso, Long> {
}