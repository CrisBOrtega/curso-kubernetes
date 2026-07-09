package org.aguzman.springcloud.mscv.cursos.services

import org.aguzman.springcloud.mscv.cursos.clients.UsuarioClientRest
import org.aguzman.springcloud.mscv.cursos.entity.Curso
import org.aguzman.springcloud.mscv.cursos.entity.CursoUsuario
import org.aguzman.springcloud.mscv.cursos.entity.Usuario
import org.aguzman.springcloud.mscv.cursos.repositories.CursoRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.stream.Collectors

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

    @Transactional(readOnly = true)
    override fun existsById(id: Long): Curso? {
        return cursoRepository.findByIdOrNull(id)
    }

    @Transactional
    override fun porIdConUsuarios(id: Long): Curso? {
        val curso = cursoRepository.findById(id).orElse(null) ?: return null
        val cu = curso.cursosUsuarios
        if(!cu.isNullOrEmpty()){
           val ids: MutableList<Long> = curso.cursosUsuarios.stream().map {
               cus -> cus.usuarioId
           }.collect(Collectors.toList())

            val usuarios: MutableList<Usuario> = client.listarAlumnosPorCurso(ids) as MutableList<Usuario>
            curso.usuarios = usuarios
        }
        return curso
    }

    @Transactional
    override fun eliminarCursoUsuarioPorId(id: Long) {
        cursoRepository.eliminarCursoUsuarioPorId(id)
    }

    @Transactional
    override fun asignarUsuario(
        usuario: Usuario,
        cursoId: Long
    ): Usuario? {
        // 1. Buscamos el curso en el repositorio y lo convertimos a un tipo nulleable de Kotlin
        val curso = cursoRepository.findById(cursoId).orElse(null)

        // Si el curso existe (no es nulo), ejecutamos todo el bloque
        return curso?.let{ cursoExistente ->
            // 2. Obtenemos el usuario desde el cliente Feign/WebClient
            val usuarioMscv = client.detalle(usuario.id)
            // 3. Obtenemos el curso y creamos la asociación
            val cursoUsuario = CursoUsuario().apply {
                usuarioId = usuarioMscv?.id
            }

            // 4. Agregamos el cursoUsuario y guardamos
            cursoExistente.addCursoUsuario(cursoUsuario)
            cursoRepository.save(cursoExistente)

            // 5. Retornamos el usuario encontrado
            usuarioMscv
        }// Si curso es null, automáticamente se salta el bloque y retorna null
    }

    @Transactional
    override fun crearUsuario(
        usuario: Usuario,
        cursoId: Long
    ): Usuario? {
        // 1. Buscamos el curso en el repositorio (retorna un Optional)
        val o = cursoRepository.findById(cursoId)
        if (o.isPresent) {
            // 2. Obtenemos el usuario desde el cliente Feign/WebClient
            val usuarioMscv = client.crear(usuario)

            // 3. Obtenemos el curso y creamos la asociación
            val curso = o.get()
            val cursoUsuario = CursoUsuario().apply {
                usuarioId = usuarioMscv?.id
            }

            // 4. Agregamos el cursoUsuario y guardamos
            curso.addCursoUsuario(cursoUsuario)
            cursoRepository.save(curso) // Recuerda pasar el 'curso' como argumento al save

            // 5. Retornamos el usuario encontrado
            return usuarioMscv
        }
        return null
    }

    @Transactional
    override fun eliminarUsuario(
        usuario: Usuario,
        cursoId: Long
    ): Usuario? {
        // 1. Buscamos el curso en el repositorio (retorna un Optional)
        val o = cursoRepository.findById(cursoId)
        if (o.isPresent) {
            // 2. Obtenemos el usuario desde el cliente Feign/WebClient
            val usuarioMscv = client.detalle(usuario.id)

            // 3. Obtenemos el curso y creamos la asociación
            val curso = o.get()
            val cursoUsuario = CursoUsuario().apply {
                usuarioId = usuarioMscv?.id
            }

            // 4. Agregamos el cursoUsuario y guardamos
            curso.removeCursoUsuario(cursoUsuario)
            cursoRepository.save(curso) // Recuerda pasar el 'curso' como argumento al save

            // 5. Retornamos el usuario encontrado
            return usuarioMscv
        }
        return null
    }
}