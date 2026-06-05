package org.aguzman.springcloud.mscv.cursos.entity

import jakarta.persistence.Column
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty

class Usuario(

    val id: Long? = null,
    var username: String = "",
    var email: String = "",
    var password: String = ""
) {
}