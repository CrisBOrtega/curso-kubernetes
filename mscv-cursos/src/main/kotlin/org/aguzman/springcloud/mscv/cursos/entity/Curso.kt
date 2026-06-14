package org.aguzman.springcloud.mscv.cursos.entity

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import jakarta.validation.constraints.NotEmpty
import org.aguzman.springcloud.mscv.cursos.entity.CursoUsuario

@Entity
@Table(name = "cursos")
class Curso (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @NotEmpty
    @Column(nullable = false, unique = true, length = 50)
    var nombre: String = "",

    @OneToMany(
        cascade = [CascadeType.ALL],
        orphanRemoval = true,
    )
    @JoinColumn(name = "curso_id")
    var cursosUsuarios: MutableList<CursoUsuario> = mutableListOf(),

    @Transient
    var usuarios: MutableList<Usuario> = mutableListOf(),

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
        return id?.hashCode() ?: javaClass.hashCode()
    }


    fun addCursoUsuario(cursoUsuario: CursoUsuario){
        cursosUsuarios += cursoUsuario

    }

    fun removeCursoUsuario(cursoUsuario: CursoUsuario){
        cursosUsuarios -= cursoUsuario

    }
}