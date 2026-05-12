# 🗄️ Guía: Repositorios con CrudRepository en Spring Boot y Kotlin

Este documento detalla cómo implementar la capa de persistencia utilizando Spring Data JPA para la entidad `Usuario`.

## 1. Implementación del Repositorio

En Spring Boot, no es necesario escribir la lógica manual para las operaciones de base de datos (CRUD). Basta con declarar una interfaz que extienda de `CrudRepository`.

```kotlin
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface UsuarioRepository : CrudRepository<Usuario, Long> {
    
    // Consultas derivadas automáticamente por Spring Data
    fun findByUsername(username: String): Usuario?
    fun findByEmail(email: String): Usuario?
    fun existsByEmail(email: String): Boolean
}
```

## 2. ¿Cómo defino atributos de tipo `private` en Kotlin?

En Kotlin, `private` y la mutabilidad (`val`/`var`) son conceptos independientes. Para hacer un atributo privado, simplemente colocas la palabra clave `private` justo antes de la declaración.

*   **`private`**: Controla la visibilidad (solo la propia clase puede acceder).
*   **`val` / `var`**: Controla la mutabilidad.

**Ejemplo de sintaxis:**

```kotlin
class Usuario {
    private val id: Long = 1L          // Privado e inmutable (solo lectura)
    private var password: String = ""  // Privado y mutable (puede reasignarse)
}
```