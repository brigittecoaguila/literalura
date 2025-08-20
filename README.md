# LiterAlura (Java 17 + Spring Boot 3 + PostgreSQL)

Proyecto base para el challenge LiterAlura (ONE - Alura Latam).

## Requisitos
- Java 17
- Maven 3.9+
- PostgreSQL 14+ (o Docker)

## Configuración rápida
```bash
docker run -d --name pg-literalura -e POSTGRES_PASSWORD=postgres \  -e POSTGRES_DB=literalura -p 5432:5432 postgres:16

export DB_URL=jdbc:postgresql://localhost:5432/literalura
export DB_USER=postgres
export DB_PASS=postgres

mvn spring-boot:run
```

## Funcionalidades
- Buscar libro por título en Gutendex y registrar si no existe.
- Listar libros, autores, autores vivos en un año, libros por idioma.
- Previene duplicados por título.

## Estructura
- `com.alura.literalura` (app principal)
- `config` (WebClient)
- `model` (JPA: Book, Author)
- `repository` (Spring Data JPA)
- `service` (lógica de catálogo + cliente Gutendex)
- `cli` (menú en consola)

¡Éxitos con el challenge! 🚀
