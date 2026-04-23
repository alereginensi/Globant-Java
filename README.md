# Curso Java, Spring Boot y SQL (Egg / Guía / prácticas)

Monorepo con **proyectos y ejercicios** de un curso de **Java** (básico a avanzado), **Maven**, **JDBC**, **JPA/Hibernate**, **Spring Boot** (web, API, Thymeleaf, seguridad) y **MySQL**, más **front** (HTML/JS en `jquery`), **PseInt** y un módulo **Python** suelto.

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
| [JavaModulo1](JavaModulo1/) | **Módulo 1**: Java intro (perímetro, comparaciones, edad, operaciones básicas, etc.). |
| [jquery](jquery/) | **HTML + JavaScript** (ejercicios numerados; abrir los `.html` en el navegador). |
| [libreria](libreria/) | **JPA/Hibernate** con Maven en subcarpeta [`demo/`](libreria/demo/) (mismo estilo que el proyecto `demojpa` del curso). |
| [libreriaapi](libreriaapi/) | **Spring Boot 3.4** (JPA, MySQL, **Security**, Lombok, `starter-web-services`): app tipo **biblioteca** en paquete `com.example.demo`, puerto **8093**. |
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

- **Spring Boot** (biblioteca, **libreriaapi**, primer proyecto):
  - Desde la carpeta del módulo (donde está el `pom.xml`): `mvn spring-boot:run`  
  - O en el IDE: aplicación `*Application.java`.
- **libreria / JPA**: entrá a `libreria/demo/` y ahí `mvn` o el IDE sobre ese `pom.xml`.
- **JPA (demojpa)**: compilar y ejecutar `com.egg.Application` (requiere **MySQL** y base preparada según `persistence.xml` / script SQL).
- **JDBC (jdbc-vivero)**: configurar conexión en el código o variables que uses; compilar y ejecutar `Main.java` (proyecto VS Code / clásico con `lib/`).
- **Ejercicios Java** sin Maven: abrir y ejecutar clases con `main` o configurar a mano en el IDE.

### Spring — base de datos

- **biblioteca** (`spring-biblioteca-egg/biblioteca/`): esquema `biblioteca`; variables opcionales `DB_USER` / `DB_PASSWORD` (ver `application.properties`).
- **libreriaapi**: esquema `libreriaapibbdd`, puerto **8093**; revisá usuario/contraseña en `application.properties` y creá la base en MySQL.

**No** subas credenciales reales de producción: usá `application-local.properties` (ignorado en `.gitignore` si lo configurás) o variables de entorno.

---

## Licencia y uso

Código de **aprendizaje y prácticas** de curso. Si lo reutilizás, citá el origen y revisá requisitos de la institución. Sin licencia explícita = derechos reservados por defecto; podés añadir una `LICENSE` si querés dejar claro el uso (MIT, Apache-2.0, etc.).

---

## Más detalle interno (convenciones, módulos)

Si tenés el archivo **`context.md` en local** (no se versiona: está en `.gitignore`), ahí va el mapa fino para vos o para IA. En GitHub solo aplica este **README**.
