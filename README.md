# Resumen de Cambios: Relación entre Cursos y Usuarios

Se muestra la evolución de la capa de dominio y de servicios en el microservicio de Spring Boot (`mscv-cursos`). El objetivo principal de estos cambios es establecer la estructura necesaria para vincular **Cursos** con **Usuarios**.

A continuación, se detalla la explicación de los cambios archivo por archivo:

## 1. `Curso.kt` (Entidad Principal)
Se ha modificado la entidad `Curso` para soportar la relación con los usuarios que pertenezcan a él.
* **Relación `@OneToMany`:** Se agregó el atributo `cursosUsuarios`, que es una lista de objetos `CursoUsuario`. Se configuró con `CascadeType.ALL` y `orphanRemoval = true`, lo que significa que el ciclo de vida de estos registros dependerá completamente del curso (si se borra un curso o se remueve un elemento de la lista, se borrará en la base de datos).
* **Atributo `@Transient`:** Se añadió una lista `usuarios` (de tipo `Usuario`). Al estar marcada como `@Transient`, JPA no intentará guardarla en la base de datos. Servirá para poblar los datos completos de los usuarios (probablemente trayéndolos de otro microservicio) y mostrarlos en las respuestas JSON.
* **Métodos auxiliares:** Se agregaron `addCursoUsuario` y `removeCursoUsuario` para manejar correctamente la adición y eliminación de elementos en la lista de `cursosUsuarios`, manteniendo la sincronización orientada a objetos.

## 2. `CursoUsuario.kt` (Entidad Intermedia / Relación)
Este archivo pasó de ser una clase vacía a una entidad completa de JPA (`@Entity`).
* **Mapeo a tabla:** Se mapeará a la tabla `cursos_usuarios` en la base de datos.
* **Estructura:** Contiene su propia llave primaria autoincremental (`id`) y guarda la referencia al usuario a través del campo `usuarioId` (el cual es único para evitar que el mismo usuario se asigne varias veces de la misma manera, aunque la restricción de unicidad aquí es global al campo, revisar si aplica a nivel de tabla completa o par curso-usuario).
* **`equals`:** Se sobrescribió el método `equals` basándose en el `id` para que la gestión de estas entidades dentro de colecciones (como la lista en `Curso`) funcione de forma óptima y sin errores.

## 3. `Usuario.kt` (Modelo de Datos)
Pasó de ser una clase vacía a un modelo de datos estructurado.
* Se le añadieron las propiedades clásicas de un usuario: `id`, `username`, `email` y `password`.
* *Nota:* No está anotada con `@Entity`, lo que refuerza la idea de que los usuarios se gestionan en otro microservicio y esta clase actúa como un DTO (Data Transfer Object) o modelo de dominio para mapear la información que llega por red.

## 4. `ICursoService.kt` (Interfaz del Servicio)
Se amplió el contrato del servicio de cursos para incluir operaciones relacionadas con la gestión de usuarios dentro de un curso específico.
* Se agregaron las firmas para tres nuevos métodos:
    * `asignarUsuario(usuario: Usuario, cursoId: Long)`: Para vincular un usuario existente a un curso.
    * `crearUsuario(usuario: Usuario, cursoId: Long)`: Probablemente para crear el usuario en el microservicio correspondiente y de paso asignarlo al curso.
    * `eliminarUsuario(usuario: Usuario, cursoId: Long)`: Para desvincular a un usuario del curso.

## 5. `CursoServiceImpl.kt` (Implementación del Servicio)
Se añadieron las implementaciones obligatorias de los nuevos métodos definidos en la interfaz `ICursoService`.
* Actualmente, estos métodos (`asignarUsuario`, `crearUsuario`, `eliminarUsuario`) arrojan un error `TODO("Not yet implemented")`. El próximo paso en el desarrollo será programar la lógica de negocio real de estas funciones.

---
**Conclusión:**
Estos cambios preparan el terreno para que el microservicio de cursos pueda registrar qué usuarios están inscritos o asignados a cada curso, utilizando el patrón de almacenar solo el ID del usuario (`CursoUsuario`) y manteniendo la información transitoria en memoria (`Usuario`) para evitar acoplamiento fuerte en la base de datos con el microservicio de usuarios.}