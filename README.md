# Curso Java, Spring Boot y SQL (Egg / Guía / prácticas)

Monorepo con **proyectos y ejercicios** de un curso de **Java** (básico a avanzado), **Maven**, **JDBC**, **JPA/Hibernate**, **Spring Boot** (web + Thymeleaf + seguridad) y **MySQL**, más material auxiliar (PseInt, un módulo Python suelto).

Cada **carpeta** es un **bloque** casi **independiente** (mismo repo para ver la evolución en un solo lugar).

---

## Requisitos generales

| Herramienta | Notas |
|------------|--------|
| **JDK** | 17 para proyectos **Spring** y JPA; algunos módulos Maven apuntan a **Java 20** en su `pom.xml` (ajusta a tu instalación o unifica a 17/21 en local). |
| **Maven** | `mvn` en PATH para los proyectos con `pom.xml`. |
| **MySQL** | Donde pida conexión (biblioteca, JPA, scripts SQL, JDBC). Crea la base o usa el script indicado. |

Clonar, abrir en el IDE, y abrir la carpeta del **módulo** que te interese.

---

## Qué hay en cada carpeta (mapa)

| Carpeta | Contenido |
|---------|-----------|
| [java-basico-ejercicios](java-basico-ejercicios/) | Java **puro por temas** (bucles, strings, arreglos, POO, clases abstractas, mini Sistema, etc.). |
| [pseint-guia-egg](pseint-guia-egg/) | Ejercicios en **PseInt** (pseudocódigo; no es Java). |
| [sql-mysql](sql-mysql/) | **Scripts** `.sql` (DDL, DML, JOINs, integradora NBA, vivero, etc.). |
| [maven-junit-mockito](maven-junit-mockito/) | Proyectos **Maven**: primer proyecto, **calificaciones** con JUnit, **Mockito** de pruebas. |
| [jdbc-vivero](jdbc-vivero/) | **JDBC** contra el **modelo vivero** (entidades, DAO, `Main` en la raíz de `src`). |
| [jpa-hibernate-vivero](jpa-hibernate-vivero/demojpa/) | **JPA + Hibernate 6** (`persistence.xml`, prueba de `EntityManager`). |
| [spring-primer-proyecto](spring-primer-proyecto/proyectoprueba/) | **Spring Boot 3.4** mínimo: **web** (hola mundo / estático). |
| [spring-biblioteca-egg](spring-biblioteca-egg/biblioteca/) | App **biblioteca**: **Thymeleaf**, **JPA**, **MySQL o H2**, **Spring Security**, autores, editoriales, libros, usuarios, imágenes. |
| [python-0x16-api](python-0x16-api/) | Scripts **Python** (tema suelto; no es parte del core Java). |

Rutas "útiles" para ejecutar: las que tienen un **`pom.xml`** (ve subcarpeta) o en JDBC el `Main` bajo `src/`.

---

## Cómo ejecutar (resumen)

- **Spring Boot** (biblioteca o primer proyecto):
  - Desde la carpeta del módulo: `mvn spring-boot:run`  
  - O en el IDE: aplicación `*Application.java`.
- **JPA (demojpa)**: compilar y ejecutar `com.egg.Application` (requiere **MySQL** y base preparada según `persistence.xml` / script SQL).
- **JDBC (jdbc-vivero)**: configurar conexión en el código o variables que uses; compilar y ejecutar `Main.java` (proyecto VS Code / clásico con `lib/`).
- **Ejercicios Java** sin Maven: abrir y ejecutar clases con `main` o configurar a mano en el IDE.

### Spring `biblioteca` — base de datos

En `application.properties` la app usa **MySQL** (host local, esquema `biblioteca`). Crea la base y **ajusta** usuario, contraseña y puerto a tu entorno, o deja H2 en perfil de memoria si lo añadís en un perfil (por ahora el proyecto apunta a MySQL de curso). **No** subas a un repo **público** credenciales reales de producción: usa `application-local.properties` (ignorado en `.gitignore` si lo usás) o variables de entorno.

---

## Licencia y uso

Código de **aprendizaje y prácticas** de curso. Si lo reutilizás, citá el origen y revisá requisitos de la institución. Sin licencia explícita = derechos reservados por defecto; podés añadir una `LICENSE` si querés dejar claro el uso (MIT, Apache-2.0, etc.).

---

## Más detalle interno (convenciones, módulos)

Ver [context.md](context.md) (orientado a que **vos** o otra **IA** retomen el contexto en este repo).
