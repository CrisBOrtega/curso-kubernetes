# Análisis de Cambios en el Commit

Este commit implementa la **lógica de integración y persistencia entre dos microservicios** (`mscv-cursos` y un microservicio de usuarios) utilizando un cliente Feign en un entorno Spring Cloud, adaptando además el código a las buenas prácticas y modismos idiomáticos de **Kotlin**.

---

## 1. Implementación de Métodos de Negocio (`CursoServiceImpl`)
Anteriormente, las operaciones clave para gestionar la relación entre cursos y usuarios estaban marcadas con `TODO("Not yet implemented")`. En este commit se ha desarrollado por completo el flujo de datos:

* **`asignarUsuario`**: Busca un curso por su ID, consulta los datos del usuario en el microservicio externo a través de Feign (`client.detalle`), crea una entidad intermedia de asociación (`CursoUsuario`), la vincula al curso y persiste los cambios.
* **`crearUsuario`**: Mismo flujo, pero en lugar de consultar un usuario existente, solicita al microservicio de usuarios que cree uno nuevo (`client.crear`) antes de asociarlo al curso.
* **`eliminarUsuario`**: Realiza el proceso inverso; busca el curso, valida el usuario externamente y rompe la asociación usando `curso.removeCursoUsuario` antes de actualizar la base de datos.

---

## 2. Optimización Idiomática y Funciones de Alcance (Scope Functions)
Se reemplazaron estructuras tradicionales de Java por herramientas nativas y más expresivas de Kotlin para manipular objetos y colecciones de forma limpia:

* **Uso de la función de alcance (`apply`)**: Al instanciar `CursoUsuario`, se utiliza el bloque `apply`. Esto permite configurar las propiedades del objeto recién creado en su propio contexto antes de que sea asignado a la variable, eliminando la necesidad de repetir el nombre de la variable en cada asignación:
  ```kotlin
  val cursoUsuario = CursoUsuario().apply {
      usuarioId = usuarioMscv?.id // 'this' hace referencia a la instancia de CursoUsuario
  }
  
## 3. Robustez frente a Nulos (Null-Safety)
El commit introduce un manejo defensivo y seguro de nulos para aprovechar el sistema de tipos de Kotlin y evitar excepciones en tiempo de ejecución:

* **Feign Client Flexibilizado (Tipos Nullables):** En la interfaz UsuarioClientRest, el parámetro @PathVariable id se cambió de un tipo seguro obligatorio Long a un tipo nullable Long?. Esto previene fallos de tipado si el microservicio intenta consultar un usuario cuyo ID sea nulo en ese momento del flujo:
```kotlin
fun detalle(@PathVariable id: Long?): Usuario?
```
* **Navegación Segura (?.):** En el servicio, al asignar el ID del usuario, se utiliza el operador de navegación segura (usuarioMscv?.id). Si la respuesta del microservicio externo llega nula, el flujo no rompe por un NullPointerException, sino que asigna un valor nulo de manera segura.

* **Refactorización de hashCode() con Operador Elvis (?:):** Se modificó la entidad Curso para que el cálculo del hash dependa del ID de la entidad de forma segura. Si el objeto aún no ha sido persistido en la base de datos y su id es nulo, el operador Elvis redirige el flujo al hash por defecto de la clase:
###

 ```kotlin
return id?.hashCode() ?: javaClass.hashCode()