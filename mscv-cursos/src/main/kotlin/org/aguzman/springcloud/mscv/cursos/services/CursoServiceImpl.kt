package org.aguzman.springcloud.mscv.cursos.services

import org.aguzman.springcloud.mscv.cursos.clients.UsuarioClientRest
import org.aguzman.springcloud.mscv.cursos.entity.Curso
import org.aguzman.springcloud.mscv.cursos.entity.Usuario
import org.aguzman.springcloud.mscv.cursos.repositories.CursoRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class CursoServiceImpl(
    private val cursoRepository: CursoRepository,
    private val client: UsuarioClientRest

): ICursoService {


    override fun findAll(): List<Curso> {
        return cursoRepository.findAll().toList()
    }

    @Transactional
    override fun save(curso: Curso): Curso {
        return cursoRepository.save(curso)
    }

    @Transactional
    override fun delete(id: Long) {
        cursoRepository.deleteById(id)
    }


    override fun existsById(id: Long): Curso? {
        return cursoRepository.findByIdOrNull(id)
    }

    override fun asignarUsuario(
        usuario: Usuario,
        cursoId: Long
    ): Usuario? {
        TODO("Not yet implemented")
    }

    override fun crearUsuario(
        usuario: Usuario,
        cursoId: Long
    ): Usuario? {
        TODO("Not yet implemented")
    }

    override fun eliminarUsuario(
        usuario: Usuario,
        cursoId: Long
    ): Usuario? {
        TODO("Not yet implemented")
    }
}