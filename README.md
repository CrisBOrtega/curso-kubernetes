# Detalle Completo de Cambios en Microservicio de Usuarios (`mscv-usuarios`)
Se introduce un nuevo endpoint y la lógica necesaria para buscar y listar usuarios de forma masiva a partir de una lista de IDs (`/usuarios-por-curso`). Esto permite que otros componentes o microservicios (como el de cursos) obtengan los datos detallados de los alumnos inscritos.

---

## 1. Cambios en el Controlador
**Archivo:** `mscv-usuarios/src/main/kotlin/org/aguzman/springcloud/mscv/usuarios/controllers/UsuarioController.kt`

### Código Añadido
* Se agregó la importación de: `import org.springframework.web.bind.annotation.RequestParam`
* Se creó el nuevo endpoint:

```kotlin
// 6. BUSCAR POR IDS DE USUARIOS
@GetMapping("/usuarios-por-curso")
fun listarAlumnosPorCurso(@RequestParam ids: List<Long>): ResponseEntity<Any> {
    return ResponseEntity.ok(service.listarPorIds(ids))
}
```

* **Ruta**: /usuarios-por-curso mediante método GET.

* **Funcionamiento:** El endpoint recibe un parámetro de consulta obligatorio llamado ids que espera una lista de números (ej. /usuarios-por-curso?ids=1,2,3). Al invocarse, delega la búsqueda a la capa de servicio y encapsula el resultado dentro de una respuesta HTTP 200 OK.

## 2. Cambios en la Interfaz del Servicio

* **Archivo:** mscv-usuarios/src/main/kotlin/org/aguzman/springcloud/mscv/usuarios/services/IUsuarioService.kt


* **Código Añadido:**
```kotlin
fun listarPorIds(ids: Iterable<Long>): List<Usuario>
```

* **Funcionamiento:**
Define el contrato formal del nuevo método en la interfaz del servicio. Especifica que la función llamada listarPorIds debe aceptar cualquier colección iterable de identificadores (Iterable<Long>) y que su responsabilidad final es retornar una lista estructurada de objetos de tipo Usuario.


## 3. Cambios en la Implementación del Servicio
   
* **Archivo:** mscv-usuarios/src/main/kotlin/org/aguzman/springcloud/mscv/usuarios/services/UsuarioServiceImpl.kt


* **Código Añadido:**
```kotlin
override fun listarPorIds(ids: Iterable<Long>): List<Usuario> {
return usuarioRepository.findAllById(ids) as List<Usuario>;
}
```


* **Funcionamiento:**
Implementa la lógica del negocio resolviendo la firma de la interfaz. Hace uso del método heredado findAllById(ids) de Spring Data JPA, el cual abstrae y ejecuta una consulta SQL optimizada (equivalente a un SELECT * FROM usuarios WHERE id IN (...)). Finalmente, realiza un casteo explícito (as List<Usuario>) para asegurar la coherencia del tipo de retorno requerido.