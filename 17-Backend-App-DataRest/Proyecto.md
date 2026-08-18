# Proyecto — Sección 18: Backend App (Spring Data REST)

## Contexto

Proyecto backend nuevo aparte: expones `Equipo` automáticamente vía Spring Data REST, para que lo consuman los frontends de las próximas dos secciones.

## Pasos concretos

1. Crea el proyecto `ligapro-data-rest` (Maven, Spring Boot) — es un proyecto aparte de `ligapro`.
2. Agrega `spring-boot-starter-data-rest` al `pom.xml`.
3. Crea la entity `Equipo` (ver diagrama; los mismos atributos que ya usaste en `ligapro`, pero este es un proyecto nuevo así que la vuelves a crear aquí).
4. Crea `EquipoRepository extends JpaRepository<Equipo, Long>`.
5. Configura `RepositoryRestConfigurer` para que los ids se incluyan en las respuestas JSON (por defecto Spring Data REST los oculta).
6. Prueba en Postman los endpoints autogenerados (`/equipos`, `/equipos/{id}`).

**Clases a crear:**

```
Equipo
├── id: Long
├── nombre: String
├── ciudad: String
├── fundacion: Integer
└── capacidadEstadio: Integer

EquipoRepository extends JpaRepository<Equipo, Long>
```

## Reto adicional

Documenta en Notes.md 3 ventajas y 3 desventajas vs. el controlador manual de la sección 12.

## Criterios de aceptación

- [ ] El CRUD automático funciona (GET, POST, PUT, DELETE)
