package org.aguzman.springcloud.mscv.usuarios.services

import org.aguzman.springcloud.mscv.usuarios.models.entity.Usuario

interface UsuarioService {

    fun listarTodos(): List<Usuario>
    fun buscarPorId(id: Long): Usuario?
    fun guardar(usuario: Usuario): Usuario
    fun eliminar(id: Long)
    fun porEmail(email: String): Usuario ?
    fun  listarPorIds(ids: Iterable<Long>): List<Usuario>

}