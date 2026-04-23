# context.md — globant-java (monorepo de curso)

## Propósito

Un solo repositorio agrupa el **trayecto** del curso: de Java básico a Spring Boot con persistencia, sin obligar a múltiples repos.

## Layout (después de ordenar nombres)

- **java-basico-ejercicios**: Fuentes `.java` sueltas por temática (`clase1`…, `BucleFor`, `POO`, `sistema_de_gestion`, etc.). Sin Maven; IDE proyecta o ejecuta clases puntuales.
- **pseint-guia-egg**: Solo `Pseint/*.psc` (no compila con JVM).
- **sql-mysql**: Scripts de práctica; nombres autodescriptivos (`consultas_*.sql`, `creacion_db_vivero.sql`, etc.).
- **maven-junit-mockito**:
  - `MavenGlobant/primerproyecto`, `MavenGlobant/calificaciones`, `probandomockito` — cada uno con su `pom.xml` y tests JUnit / Mockito según módulo.
- **jdbc-vivero**: Proyecto estilo “Java Project” (carpeta `src`, a veces JARs en `lib/`, README genérico de VS Code). `Main` en `src/Main.java` (paquetes default o por carpeta). No hay `pom` en raíz de este módulo.
- **jpa-hibernate-vivero/demojpa**: `pom.xml` + `META-INF/persistence.xml` + prueba con `EntityManager` (`com.egg.Application`).
- **spring-primer-proyecto/proyectoprueba**: Spring Boot web mínimo, Java 17 (parent 3.4.x).
- **spring-biblioteca-egg/biblioteca**: Proyecto **grande** del curso: `com.egg.biblioteca` — entidades, servicios, controladores, Thymeleaf, Security, MySQL/H2. Puerto por defecto **8092** (ver `application.properties`).

## Stack repetido

- **Java**: 17 en Spring; otros POMs pueden listar 20 (corregir localmente al JDK instalado).
- **Spring Boot**: 3.4.x, starter web, data JPA, thymeleaf, security, H2+MySQL en biblioteca.
- **SQL / persistencia**: MySQL en scripts y apps; H2 con scope runtime en Spring para tests/local según config.

## Convención de commits (sugerida)

- Prefijos: `docs:`, `fix(spring-biblioteca):`, `chore:`, `sql:`.
- Un módulo por commit cuando el cambio sea grande (facilita revisar).

## GitHub

- **`.gitignore` en la raíz** ignora `target/`, `bin/`, `*.class`, `*.session.sql`, caché de IDEs, entornos Python, etc.
- Tras clonar, en proyectos Maven: `mvn clean` si hace falta; no versionar `target/`.
- Si antes tenías `maven-junit-mockito` o `sql-mysql` como **subrepo** (carpeta `.git` suelta), ahora el repo es **un solo monorepo** en la raíz (sin anidar `.git` dentro de carpetas del curso).

## Python suelto

- **python-0x16-api**: Código de otro módulo/tema; no afecta al build Java.
