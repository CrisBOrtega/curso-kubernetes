# Integración de OpenFeign en el Ecosistema Spring Cloud

![Arquitectura Spring Cloud y OpenFeign](edited-image.png)

## 1. Resumen de los Cambios
Los cambios realizados preparan al microservicio de cursos (`mscv-cursos`) para comunicarse a través de la red con el microservicio de usuarios (`mscv-usuarios`). Esto se hizo en tres pasos fundamentales:

* **`MscvCursosApplication.kt`**: Se agregó la anotación `@EnableFeignClients`. Esto actúa como un "interruptor" que le indica a Spring Boot que debe buscar interfaces marcadas como clientes de Feign en el proyecto y generar sus implementaciones en tiempo de ejecución.
* **`UsuarioClientRest.kt`**: Se creó la interfaz que define cómo comunicarse con el otro microservicio. Mediante la anotación `@FeignClient(name = "mscv-usuarios", url = "localhost:8001")`, se estableció que las peticiones irán al puerto 8001. Además, se definieron dos "contratos" o rutas usando las anotaciones clásicas de Spring MVC:
  * `@GetMapping("/{id}")`: Para consultar el detalle de un usuario.
  * `@PostMapping`: Para enviar un cuerpo (`@RequestBody`) y crear un usuario.
* **`CursoServiceImpl.kt`**: Se inyectó el nuevo cliente `UsuarioClientRest` en el constructor del servicio. Esto deja la herramienta lista para que, en los métodos que actualmente tienen un `TODO`, puedas llamar a `client.detalle(id)` o `client.crear(usuario)` de forma transparente.

## 2. Dependencias Utilizadas
Para que estas anotaciones funcionen, tu proyecto (probablemente en el archivo `build.gradle.kts` o `pom.xml`) tuvo que incluir la dependencia de Spring Cloud OpenFeign. Generalmente, el artefacto se ve así:

```kotlin
org.springframework.cloud:spring-cloud-starter-openfeign