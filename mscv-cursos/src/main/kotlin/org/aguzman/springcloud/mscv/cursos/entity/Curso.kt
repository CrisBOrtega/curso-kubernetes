package org.aguzman.springcloud.mscv.cursos.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.validation.constraints.NotEmpty

@Entity
@Table(name = "cursos")
class Curso (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @NotEmpty
    @Column(nullable = false, unique = true, length = 50)
    var nombre: String = ""
){
    // Sobrescribir equals y hashCode basándose ÚNICAMENTE en el ID es una práctica
    // clave en entidades JPA para evitar problemas en colecciones (Set, List)
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as Curso
        return id != null && id == other.id
    }

    override fun hashCode(): Int {
        return javaClass.hashCode()
    }
}