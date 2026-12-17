# ZENTRYX - Servicios web de autenticación

## Evidencia
GA7-220501096-AA5-EV01 - Diseño y desarrollo de servicios web.

## Descripción
Desarrollo de una API REST para el registro de usuarios y el inicio de sesión, utilizando Java y Spring Boot.

## Tecnologías utilizadas
- Java 25
- Spring Boot 4.2.0
- Maven
- MySQL
- Spring Data JPA
- BCrypt

## Funcionalidades

### Registro de usuarios
Permite registrar usuarios, validar datos obligatorios,
evitar correos y documentos duplicados y proteger
las contraseñas mediante BCrypt.

Método: POST
Ruta: /api/auth/registro

### Inicio de sesión
Verifica el correo electrónico y la contraseña.

Método: POST
Ruta: /api/auth/login

Si las credenciales son correctas, devuelve:
"Autenticación satisfactoria."

Si son incorrectas, devuelve un error HTTP 401.

## Configuración

Se requiere una base de datos MySQL llamada Zentryx
con las tablas usuario y rol configuradas.

La conexión utiliza la variable de entorno DB_PASSWORD
para evitar escribir la contraseña directamente
en application.properties.

## Ejecución

Desde la carpeta principal del proyecto:

.\mvnw.cmd spring-boot:run

La aplicación utiliza el puerto 8080.

## Control de versiones

El proyecto utiliza Git y GitHub.