package org.aguzman.springcloud.mscv.usuarios.repositories

import org.aguzman.springcloud.mscv.usuarios.models.entity.Usuario
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface UsuarioRepository: CrudRepository<Usuario, Long> {

    fun findByUsername(username: String): Usuario?
    fun findByEmail(email: String): Usuario?
    fun existsByEmail(email: String): Boolean

    @Query("select u from Usuario  u where u.email=?1")
    fun porEmail(email: String): Usuario?
}