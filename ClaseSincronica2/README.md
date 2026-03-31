# ClaseSincronica2

Aplicación de escritorio en **Java** con interfaz **Swing** para registrar empleados y guardarlos en una base de datos **MySQL** (base `empleados`, tabla `empleado`, motor **MyISAM**).

## Requisitos

- **JDK** compatible con el nivel del proyecto (configurado en `pom.xml` como **Java 25**).
- **Apache Maven** (opcional si solo usas NetBeans con compilación integrada).
- **MySQL** o **MariaDB** en ejecución, con usuario y permisos sobre la base `empleados`.

## Configuración de la base de datos

1. Ejecuta el script SQL incluido en el servidor MySQL (Workbench, línea de comandos, etc.):

   `src/main/resources/sql/schema_empleados.sql`

   Crea la base `empleados` y la tabla `empleado` con los campos: `id_empleado`, `nombre`, `direccion`, `comuna`, `telefono`.

2. Ajusta la conexión JDBC en:

   `src/main/resources/database.properties`

   Por defecto está pensado para **usuario `root` sin contraseña** y base en `localhost:3306`. Modifica `db.url`, `db.user` o `db.password` si tu entorno es distinto.

## Ejecución

### Desde NetBeans

Abre el proyecto, asegúrate de que la clase principal sea `com.mycompany.clasesincronica2.ClaseSincronica2` y ejecuta el proyecto (**Run** / F6).

### Desde la línea de comandos (Maven)

```bash
mvn compile exec:java
```

(El `pom.xml` define `exec.mainClass` con la clase anterior.)

## Uso de la aplicación

- Menú **Empleados → Crear empleado**: limpia el formulario y enfoca el campo **Nombre**.
- Completa **Nombre** (obligatorio), **Dirección**, **Comuna** y **Teléfono**.
- **Registrar empleado** inserta el registro en MySQL. Si todo va bien, se muestra el mensaje *Registro insertado con exito* y el formulario se vacía.

## Estructura relevante

| Ruta | Descripción |
|------|-------------|
| `ClaseSincronica2.java` | Punto de entrada; inicia la interfaz en el hilo de eventos de Swing. |
| `VentanaPrincipal.java` | Ventana principal, barra de menú y contenedor del formulario. |
| `PanelFormularioEmpleado.java` | Formulario y validación básica; llama al DAO al guardar. |
| `ConexionBD.java` | Lee `database.properties` y obtiene `Connection` JDBC. |
| `EmpleadoDAO.java` | Inserción en la tabla `empleado`. |
| `resources/database.properties` | URL, usuario y contraseña de MySQL. |
| `resources/sql/schema_empleados.sql` | DDL de base y tabla. |

## Dependencias

- **mysql-connector-j** (JDBC para MySQL), declarada en `pom.xml`.

## Licencia

Proyecto académico / uso local según la licencia que defina el autor.
