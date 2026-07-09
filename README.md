## Pasos para empaquetar y desplegar en docker

### Preliminares 

Modificar el archivo application.properties para que la conexion a base de 
datos sea 

### 1. Compilar el proyecto desde 0

```
.\mvnw.cmd clean package -DskipTest   
```

Este comando  es fundamental en el desarrollo de aplicaciones Java que utilizan Maven como herramienta de automatización y gestión de dependencias.

**En resumen:** Limpia el proyecto de archivos viejos y compila la aplicación desde cero para generar el archivo final listo para producción (un .jar o .war).

**El Maven Wrapper:**
```
.\mvnw.cmd 
```
Es un script incluido en la raíz del proyecto. Asegura que cualquier persona (o servidor de despliegue) que descargue tu código use exactamente la misma versión de Maven con la que se creó el proyecto, sin necesidad de tener Maven instalado previamente en el sistema.

**Fase de Limpieza:**
```
clean
```
Este es el primer "ciclo de vida" o lifecycle que le estás pidiendo ejecutar.

* Borra por completo la carpeta **target/** del proyecto. En esa carpeta se guardan las compilaciones anteriores. Si se cambia código, se borran clases o modificaron archivos de configuración, a veces pueden quedar "residuos" de la compilación vieja. clean se asegura de que se empiece con un lienzo en blanco para evitar errores fantasma.

**Fase de Empaquetado:**
```
package
```

Le dice a Maven que tome el código limpio y lo procese a través de varias etapas automáticas:

* **Validar** (validate): Revisa que el proyecto esté correcto y que toda la información necesaria esté disponible.

* **Compilar** (compile): Transforma  código fuente de Java (.java) en archivos binarios (.class) que la máquina virtual de Java puede entender.

* **Probar** (test): Ejecuta de forma automática todas las pruebas unitarias (como JUnit) que se hayan escrito. **Nota:** Si una sola prueba falla, el proceso se detiene aquí y no se genera el paquete.

* **Empaquetar** (package): Si todo lo anterior sale bien, toma los archivos compilados y los empaqueta en el formato final configurado en el archivo pom.xml (usualmente un archivo .jar para aplicaciones de consola/Spring Boot, o un .war para aplicaciones web tradicionales). Este archivo final se guardará en la (ahora renovada) carpeta target/.


### 2. Ejecutar la aplicación

```
java -jar .\target\mscv-usuarios-0.0.1-SNAPSHOT.jar
```

Después de haber limpiado y empaquetado el proyecto con el comando anterior, este es el comando que pone a ejecutar la aplicación.

Desglose al detalle de lo que está pasando:
```
java
```
Invoca a la Máquina Virtual de Java (JVM) que tienes instalada en tu sistema. Le estás diciendo a tu computadora: "Oye, necesito que arranques el entorno de Java porque vamos a correr un programa".

```
-jar
```
Este es un parámetro o flag crucial. Le indica a Java que el programa que va a ejecutar no es una clase suelta (.class), sino que viene empaquetado dentro de un archivo JAR (Java Archive).

Al usar -jar, la JVM sabe que debe buscar dentro de ese archivo un manifiesto (META-INF/MANIFEST.MF) que le indica exactamente cuál es la clase principal (la que tiene el método public static void main) para iniciar la aplicación desde ahí.

```
.\target\mscv-usuarios-0.0.1-SNAPSHOT.jar
```   
Es la ruta de archivos que apunta directamente al compilado que generó Maven.

* **.\target\:** Le dice a la consola que busque dentro de la carpeta target (que está en tu directorio actual).

* **mscv-usuarios-0.0.1-SNAPSHOT.jar:** Es el nombre del archivo final. El 0.0.1-SNAPSHOT es simplemente la versión de desarrollo en la que se encuentra el proyecto.

### 3. Creacion del archivo DockerFile

La descripcion de los procesos necesarios para añadir a una imagen existente
las capas necesarias para empaquetar el sistema compilado se hacen en un archivo *Dockerfile*
en la raiz del proyecto: en este caso **mscv-usuarios**:


```Docker
FROM eclipse-temurin:21.0.3_9-jre-alpine
LABEL authors="User"

WORKDIR /app

COPY ./target/mscv-usuarios-0.0.1-SNAPSHOT.jar .

EXPOSE 8001

ENTRYPOINT ["java", "-jar" , "mscv-usuarios-0.0.1-SNAPSHOT.jar"]
```

#### Desglose del archivo: 

```
FROM eclipse-temurin:21.0.3_9-jre-alpine
```
Es la base de todo. Le dice a Docker: "No construyas desde cero; descarga la imagen oficial de Eclipse Temurin con Java 21, versión minimalista Alpine, y úsala como cimiento". 
La imagen alpine en especifico funciona para la version de java en la cual se ejecuto el ciclo de limpieza, compilación y empaquetado.

```
WORKDIR /app
```
Establece el directorio de trabajo interno del contenedor. A partir de esta línea, cualquier comando que se ejecute (como copiar archivos o correr comandos) se hará dentro de la carpeta /app dentro del contenedor. Si la carpeta no existe, Docker la crea automáticamente.

```
COPY ./target/mscv-usuarios-0.0.1-SNAPSHOT.jar .
```
El comando **COPY** siempre toma dos argumentos: **COPY origen destino.**

* El Origen (./target/mscv-usuarios-0.0.1-SNAPSHOT.jar): Le dice a Docker de dónde sacar el archivo en tu máquina real.

* El Destino (El punto .): Aquí es donde el contexto cobra importancia. En Docker, el punto . representa el "Directorio Actual", pero su significado cambia según dónde lo mires:
  * En el Destino del COPY (dentro del Dockerfile): El punto . al final significa "copia este archivo en el directorio de trabajo actual del contenedor". Como tres líneas más arriba definiste WORKDIR /app, ese punto . se traduce exactamente como /app. Así que tu archivo JAR quedará guardado dentro del contenedor en /app/mscv-usuarios-0.0.1-SNAPSHOT.jar.

  * El Contexto de Build (Al ejecutar el comando en la terminal): Cuando tú corres en tu consola docker build -t mi-imagen ., ese punto final le dice a Docker: "Oye, lee tu contexto (tu realidad) desde esta carpeta de mi computadora". Docker toma toda esa carpeta raíz y se la envía al motor de Docker (Docker Daemon). Por eso, el origen ./target/... funciona a la perfección, porque Docker puede ver la carpeta target dentro de ese "contexto" que le diste.

```
EXPOSE 8001
```

Es una capa de documentación y configuración de red. Le avisa a Docker (y a otros desarrolladores) que el microservicio que está adentro va a escuchar peticiones en el puerto 8001.

```
ENTRYPOINT ["java", "-jar" , "mscv-usuarios-0.0.1-SNAPSHOT.jar"]
```
Es el comando ejecutable final. Cuando el contenedor se encienda, ejecutará exactamente esto en su terminal interna.
Dado que en el paso 4 usamos el punto . (que era /app), el archivo JAR está ahí mismo en la raíz del directorio de trabajo, por lo que Java lo encuentra de inmediato y arranca tu microservicio de usuarios.


### 4. Construir la imagen y ejecutar contenedor

```
$ docker build .
```
construye la imagen con base en el dockerfile qie esta en el directorio de trabajo "."
```
$ docker run -p 8001:8001 1e629c3015af
```
Construye y Ejecuta un contenedor como instancia de la imagen anterior.

