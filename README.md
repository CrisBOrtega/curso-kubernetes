# Análisis de Cambios en el Commit: Exposición de Endpoints y Manejo de Excepciones

Este commit se enfoca en tres frentes principales: **corregir el ruteo del cliente Feign**, **exponer los endpoints HTTP en el controlador** para permitir el consumo de la lógica que implementaste en el commit anterior, y aplicar **refactorizaciones idiomáticas en el servicio** junto con la gestión transaccional.

---

## 1. Ajuste en el Cliente Feign (`UsuarioClientRest`)
Se corrigió la URL base del cliente HTTP síncrono apuntando al path específico del recurso en el microservicio destino:
* **Antes:** `url = "localhost:8001"`
* **Ahora:** `url = "localhost:8001/api/usuarios"`
> **Nota:** Esto asegura que las peticiones como `client.detalle(id)` golpeen la ruta correcta (`/api/usuarios/{id}`) en lugar de la raíz del servidor.

---

## 2. Creación del Controlador (`CursoController`)
Se expusieron tres nuevos endpoints HTTP para interactuar con las operaciones de asignación, creación y eliminación de usuarios dentro de un curso, incorporando control de errores robusto:

* **`PUT /asignar-usuario/{cursoId}`**: Mapea la acción a través del cuerpo (`@RequestBody Usuario`) y la ruta.
* **`POST /crear-usuario/{cursoId}`**: Invoca la creación y asignación directa.
* **`DELETE /eliminar-usuario/{cursoId}`**: Gestiona la desvinculación.

### Gestión de Excepciones de Red y Negocio
Cada endpoint implementa un bloque `try-catch` específico para interceptar fallos de comunicación con el otro microservicio:
* Si la lógica del servicio retorna un objeto válido, responde con `HttpStatus.CREATED`.
* Si no encuentra el curso (retorna `null`), devuelve un `404 Not Found` limpio.
* **Captura de `FeignException`**: Si el microservicio de usuarios está caído o devuelve un error (por ejemplo, si el usuario no existe), el controlador captura la excepción y retorna un JSON descriptivo con un mapa de error:
  ```kotlin
  catch (e: FeignException) {
      ResponseEntity.status(HttpStatus.NOT_FOUND).body(
          mapOf("mensaje" to "No existe el usuario por el id o error en la comunicacion: ${e.message}")
      )
  }