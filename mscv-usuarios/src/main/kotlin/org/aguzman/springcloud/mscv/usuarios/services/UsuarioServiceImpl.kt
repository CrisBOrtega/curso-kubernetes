package org.aguzman.springcloud.mscv.usuarios.services

import org.aguzman.springcloud.mscv.usuarios.clients.CursoClientRest
import org.aguzman.springcloud.mscv.usuarios.models.entity.Usuario
import org.aguzman.springcloud.mscv.usuarios.repositories.UsuarioRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class UsuarioServiceImpl(
    private val usuarioRepository: UsuarioRepository,
    private val client: CursoClientRest
): UsuarioService {
    override fun listarTodos(): List<Usuario> {
        // findAll() nativo retorna un Iterable<Usuario>.
        // Usamos la función de extensión .toList() de Kotlin para convertirlo
        // limpiamente y cumplir con el contrato de nuestra interfaz.
        return usuarioRepository.findAll().toList()
    }

    override fun buscarPorId(id: Long): Usuario? {
        // Usamos la extensión "findByIdOrNull" que Spring Boot creó
        // específicamente para Kotlin. Desempaqueta el Optional automáticamente.
        return usuarioRepository.findByIdOrNull(id)
    }

    override fun guardar(usuario: Usuario): Usuario {
        // save() funciona igual que en Java, pero aprovechamos que en Kotlin
        // no necesitamos escribir "return" si usáramos la sintaxis de expresión
        // (aunque aquí mantenemos la estructura de bloque por legibilidad).
        return usuarioRepository.save(usuario)
    }

    override fun eliminar(id: Long) {
        // Simplemente delegamos la eliminación al repositorio.
        usuarioRepository.deleteById(id)
        client.eliminarCursoUsuarioPorId(id)
    }

    override fun porEmail(email: String): Usuario? {
        return usuarioRepository.porEmail(email)
    }

    override fun listarPorIds(ids: Iterable<Long>): List<Usuario> {
        return usuarioRepository.findAllById(ids) as List<Usuario>;
    }
}