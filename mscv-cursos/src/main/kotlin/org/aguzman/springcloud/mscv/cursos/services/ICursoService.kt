package org.aguzman.springcloud.mscv.cursos.services

import org.aguzman.springcloud.mscv.cursos.entity.Curso
import org.aguzman.springcloud.mscv.cursos.entity.Usuario

interface ICursoService {

    fun findAll(): List<Curso>
    fun save(curso: Curso): Curso
    fun delete(id: Long)
    fun existsById(id: Long): Curso?
    fun porIdConUsuarios(id: Long): Curso?

    fun eliminarCursoUsuarioPorId(id: Long)

    fun asignarUsuario(usuario: Usuario, cursoId: Long): Usuario?
    fun crearUsuario(usuario: Usuario, cursoId: Long): Usuario?
    fun eliminarUsuario(usuario: Usuario, cursoId: Long): Usuario?


}