package org.aguzman.springcloud.mscv.usuarios.models.entity

import jakarta.persistence.Column
import jakarta.persistence.ColumnResult
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty

@Entity
@Table(name = "usuarios")

class Usuario (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @NotBlank
    @Column(nullable = false, unique = true, length = 50)
    var username: String = "",

    @NotEmpty
    @NotBlank
    @Email
    @Column(nullable = false, unique = true, length = 100)
    var email: String = "",

    @NotEmpty
    @NotBlank
    @Column(nullable = false)
    var password: String = ""
){
    // Sobrescribir equals y hashCode basándose ÚNICAMENTE en el ID es una práctica
    // clave en entidades JPA para evitar problemas en colecciones (Set, List)
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as Usuario
        return id != null && id == other.id
    }

    override fun hashCode(): Int {
        return javaClass.hashCode()
    }
}