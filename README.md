## 1. Implementación del Servicio: Estilo Idiomático Kotlin

La implementación de la interfaz `UsuarioService` (capa de negocio) se realiza delegando las operaciones al repositorio, pero aprovechando las características nativas de Kotlin para un código más limpio y seguro.


## 2. Recomendaciones de Arquitectura: Null Safety vs Optional

Al diseñar la capa de servicio en un ecosistema Spring Boot con Kotlin, surge el debate sobre cómo manejar los valores nulos al consultar la base de datos (por ejemplo, cuando un ID no existe).

Aunque Spring Data (basado en Java) retorna un `java.util.Optional` por defecto en su método `findById`, **la mejor práctica en Kotlin es utilizar su sistema nativo de Null Safety (`Tipo?`)**.

### ¿Por qué elegir el estilo idiomático de Kotlin (`?`) sobre `Optional`?

1. **Rendimiento y Eficiencia de Memoria:**
   `Optional` es una clase envoltorio (wrapper). Al usarla, la Máquina Virtual de Java (JVM) debe instanciar un objeto adicional en memoria solo para "envolver" al usuario. El sistema de Null Safety de Kotlin (`?`) se maneja a nivel del compilador, evaluando los nulos sin crear objetos extra bajo el capó.
2. **Sintaxis más Limpia y Expresiva:**
   El consumo de estos servicios en los Controladores REST resulta mucho más limpio gracias al operador Elvis (`?:`).
    * *Con Kotlin nativo:* `val user = service.buscarPorId(1) ?: throw NotFoundException()`
    * *Con Optional:* `val user = service.buscarPorId(1).orElseThrow { NotFoundException() }`

---

### Implementación Completa (Estilo Idiomático)

A continuación, se presenta la arquitectura recomendada para la capa de negocio aplicando estos principios.

#### 1. La Interfaz (`UsuarioService.kt`)
Define el contrato de las operaciones CRUD, estableciendo que la búsqueda por ID puede retornar nulo de forma segura.

```kotlin
interface UsuarioService {
    
    // Retorna una lista estructurada con todos los registros
    fun listarTodos(): List<Usuario>
    
    // Retorna un Usuario nulable (Usuario?) previendo que el ID no exista
    fun buscarPorId(id: Long): Usuario?
    
    // Recibe el objeto, lo persiste y retorna la instancia con su ID autogenerado
    fun guardar(usuario: Usuario): Usuario
    
    // Ejecuta la eliminación basada en la clave primaria
    fun eliminar(id: Long)
}
```
#### 2. La implementacion (`UsuarioServiceImpl.kt`)
```kotlin
@Service
class UsuarioServiceImpl(
private val usuarioRepository: UsuarioRepository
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
    }
}
```
