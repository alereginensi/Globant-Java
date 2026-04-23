# jdbc-vivero (curso)

Ejercicio de **JDBC** sobre el dominio **Vivero** (clientes, pedidos, productos, etc.): clases de **entidad**, **DAO** y **servicios**; `Main` en `src/Main.java`.

## Cómo correr

1. Tener **MySQL** creada con el esquema de los scripts (por ejemplo [sql-mysql/creacion_db_vivero.sql](../sql-mysql/creacion_db_vivero.sql) en el repo, si aplica a tu entorno local).
2. Ajustar **URL, usuario y contraseña** donde corresponda en el código de persistencia (o variables que uses).
3. En **VS Code** con extensión Java, o con tu IDE, compilar y ejecutar `Main`.

Carpeta `lib/` reservada para **drivers** (por ejemplo conector MySQL) si el classpath del IDE apunta allí. La estructura genérica (src / lib / out o bin) sigue la guía de Java en VS Code.

## Archivos `.session.sql`

Son **sesiones de editor**; en el repositorio raíz suelen **ignorarse** en git (ver `.gitignore`).
