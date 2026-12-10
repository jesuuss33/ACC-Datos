## Integrantes
- Oscar Fernandez
- Ruben Vazquez
- Alvaro Tarancon
- Guille Lavado
- Jesus De María Valderas

# Persistencia de una biblioteca (PostgreSQL objeto-relacional)

Aplicación Java mínima con menú por consola para gestionar la entidad `Libro` sobre PostgreSQL mediante JDBC, utilizando el tipo compuesto objeto-relacional `datos_edicion (editorial, anno)` en la columna `edicion` de la tabla `libros`.

## Base de datos y permisos
1. Crear la base de datos:
   `CREATE DATABASE biblioteca;`
2. Conectado a `biblioteca`, ejecutar el script `sql/libreria.sql` (borra y vuelve a crear la tabla y el tipo compuesto).
3. Si usas un usuario distinto a `postgres` (por ejemplo `alumno`), asígnale permisos de conexión a la base de datos, uso del esquema y privilegios sobre las tablas, tipos y secuencias correspondientes.

## Configuración
Configura `db.properties` en la carpeta raíz del proyecto con:
- `url` (por ejemplo `jdbc:postgresql://localhost:5432/biblioteca`)
- `user` y `password` de tu entorno local

Al subir a GitHub, dejamos `password=cambia_esto` para no exponer credenciales reales.

## Ejecución y prueba de persistencia
- Requiere **Java 17 o superior**, **Maven** y **PostgreSQL** en ejecución.
- Abre el proyecto en **IntelliJ IDEA** desde la carpeta raíz, resuelve dependencias con Maven y ejecuta `org.example.Main`.
- Las capturas de la prueba de persistencia (insertar, cerrar, listar tras reiniciar, modificar/eliminar y comprobar) se guardan en `capturas/`.