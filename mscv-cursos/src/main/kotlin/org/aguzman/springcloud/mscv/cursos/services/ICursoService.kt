package org.aguzman.springcloud.mscv.cursos.services

import org.aguzman.springcloud.mscv.cursos.entity.Curso

interface ICursoService {

    fun findAll(): List<Curso>
    fun save(curso: Curso): Curso
    fun delete(id: Long)
    fun existsById(id: Long): Curso?
}