# Proyecto — Sección 9: JPA e Hibernate

## Contexto

Sigues en `ligapro`. El registro de equipos sale de memoria y entra en MySQL. El `EquipoService` no cambia; solo el repository.

## Pasos concretos

1. Agrega `spring-boot-starter-data-jpa` y el driver de MySQL al `pom.xml`.
2. Anota `Equipo` con `@Entity`, `@Id` y `@GeneratedValue` (mismos atributos de la sección 3, ahora persistentes).
3. Borra `EquipoRepositoryMemoria` y `EquipoRepositoryJson` (sección 3), y reemplázalas por una única interfaz `EquipoRepository extends CrudRepository<Equipo, Long>`.
4. En `application.properties`, configura `spring.datasource.url`, `spring.datasource.username`, `spring.datasource.password` y `spring.jpa.hibernate.ddl-auto=update`.
5. **Crea `src/main/resources/data.sql`** con `INSERT INTO` para los 9 equipos de ejemplo del Modelo de Datos (los 5 que antes vivían en `EquipoRepositoryMemoria` + los 4 de `equipos.json`). Spring Boot lo ejecuta solo al arrancar. Sin este paso tu tabla `equipo` queda vacía y no vas a poder probar ninguna consulta de este apartado — el `POST` para insertar por API recién llega en la sección 12.
6. Agrega a `EquipoRepository` los métodos `findByCiudad(String ciudad)` y `findByFundacionBetween(Integer desde, Integer hasta)`.
7. Agrega una consulta con `@Query` en JPQL para un caso que un Query Method no resuelva bien (por ejemplo, traer solo nombre y ciudad).
8. Crea `EquipoResumenDto` (ver diagrama) y una consulta JPQL que lo devuelva directamente: `new com.ligapro.dto.EquipoResumenDto(e.nombre, e.ciudad)`.
9. Agrega tres consultas más en `EquipoRepository`: una con `DISTINCT`, una con `ORDER BY`, y una con una función de agregación (`COUNT`, `MAX`, `MIN` o `AVG`).
10. Agrega una subquery (por ejemplo, equipos con capacidad de estadio mayor al promedio) y una consulta con `WHERE ... IN`.

**Clases a crear:**

```
EquipoResumenDto
├── nombre: String
└── ciudad: String
```

## Reto adicional

Crea un endpoint `/estadisticas` que combine filtro + orden + agregación en una sola respuesta.

## Criterios de aceptación

- [ ] El registro de equipos persiste entre reinicios (está en MySQL)
- [ ] La tabla `equipo` ya tiene datos apenas arranca la app (gracias a `data.sql`), sin necesidad de insertarlos a mano
- [ ] Cada tipo de consulta funciona: Query Method, @Query, funciones de agregación
