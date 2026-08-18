# Proyecto — Sección 12: Spring Web API RESTful - CRUD

## Contexto

Sigues en `ligapro`. Expones los cinco endpoints REST standard (GET, GET by id, POST, PUT, DELETE) con validación y manejo de errores, para `Equipo`, `Jugador`, `Torneo` y `Arbitro` — y una API algo más rica para `Partido`, que es "el corazón del sistema" pero hasta ahora solo tiene un endpoint de demostración (sección 4) con un partido hardcodeado. Todas estas entities ya son `@Entity` desde la sección 11 (con datos de ejemplo cargados vía `data.sql`), pero ninguna tiene todavía una forma real de crearse/editarse por HTTP.

Paquete nuevo: todos los `*Dto` de esta sección van en `dto/` (ver `00-LigaPro-Estructura-Proyecto.md`); los `*Controller` nuevos van en `controller/`, junto a `EquipoController`.

## Pasos concretos

1. Completa tu `EquipoController` (creado en la sección 3, bajo `/api/equipos`, con `GET` únicamente) hasta tener el CRUD completo: agrégale `POST`, `PUT` y `DELETE`.
2. Devuelve `ResponseEntity` con códigos HTTP correctos (201, 204, 404, 400).
3. Crea `EquipoDto` con validación (nombre no vacío, fundación positiva, capacidad positiva).
4. Personaliza la respuesta de error de validación.
5. Externaliza mensajes de validación a `messages.properties`.
6. Crea una validación personalizada por clase para reglas cruzadas (por ejemplo: el año de fundación no puede ser mayor al año actual).
7. Convierte esa validación en una anotación propia (`@AnioFundacionValido`).
8. Agrega una anotación que valide contra la BD (nombres de equipo duplicados).
9. Crea `JugadorDto` con validación (nombre y apellido no vacíos, dorsal entre 1 y 99, posición dentro de los valores válidos).
10. Crea `JugadorController` bajo `/api/jugadores` con el mismo CRUD de 5 endpoints, siguiendo el mismo patrón que `EquipoController` (incluye el `equipoId` al crear/editar un jugador, para asociarlo a su `Equipo`).
11. Crea `TorneoDto` (nombre, temporada, fechaInicio, fechaFin) y `TorneoController` bajo `/api/torneos` con el CRUD de 5 endpoints, más `POST /api/torneos/{id}/equipos/{equipoId}` y `DELETE /api/torneos/{id}/equipos/{equipoId}` para inscribir/desinscribir equipos (la relación `@ManyToMany` de la sección 11).
12. Crea `ArbitroDto` (nombre, licencia) y `ArbitroController` bajo `/api/arbitros` con el mismo CRUD de 5 endpoints.
13. Crea `PartidoDto` (`torneoId`, `equipoLocalId`, `equipoVisitanteId`, `arbitroId`, `fecha`) y `PartidoController` bajo `/api/partidos`: `POST /api/partidos` (crea el partido, arranca en 0-0), `GET /api/partidos` y `GET /api/partidos/{id}` (incluye la lista de eventos y el marcador calculado), `POST /api/partidos/{id}/eventos` (recibe un `EventoPartidoDto` con `jugadorId`, `equipoId`, `tipo` y `minuto`, agrega el evento y recalcula el marcador), y `DELETE /api/partidos/{id}`. Esto reemplaza al endpoint de demostración de la sección 4 — ese devolvía un partido hardcodeado solo para practicar DI, este ya persiste en MySQL de verdad.

**Clases a crear:**

```
EquipoDto
├── nombre: String (@NotBlank)
├── fundacion: Integer (@AnioFundacionValido)
└── capacidadEstadio: Integer (@Positive)

EquipoController
├── GET /api/equipos
├── GET /api/equipos/{id}
├── POST /api/equipos
├── PUT /api/equipos/{id}
└── DELETE /api/equipos/{id}

JugadorDto
├── nombre: String (@NotBlank)
├── apellido: String (@NotBlank)
├── dorsal: Integer (@NotNull, entre 1 y 99)
├── posicion: String
└── equipoId: Long

JugadorController
├── GET /api/jugadores
├── GET /api/jugadores/{id}
├── POST /api/jugadores
├── PUT /api/jugadores/{id}
└── DELETE /api/jugadores/{id}

TorneoDto
├── nombre: String (@NotBlank)
├── temporada: String
├── fechaInicio: LocalDate
└── fechaFin: LocalDate

TorneoController
├── GET /api/torneos
├── GET /api/torneos/{id}
├── POST /api/torneos
├── PUT /api/torneos/{id}
├── DELETE /api/torneos/{id}
├── POST /api/torneos/{id}/equipos/{equipoId}    → inscribe un equipo
└── DELETE /api/torneos/{id}/equipos/{equipoId}  → desinscribe un equipo

ArbitroDto
├── nombre: String (@NotBlank)
└── licencia: String (@NotBlank)

ArbitroController
├── GET /api/arbitros
├── GET /api/arbitros/{id}
├── POST /api/arbitros
├── PUT /api/arbitros/{id}
└── DELETE /api/arbitros/{id}

PartidoDto
├── torneoId: Long
├── equipoLocalId: Long
├── equipoVisitanteId: Long
├── arbitroId: Long
└── fecha: LocalDateTime

EventoPartidoDto
├── jugadorId: Long
├── equipoId: Long
├── tipo: String (GOL, TARJETA_AMARILLA, TARJETA_ROJA)
└── minuto: Integer

PartidoController
├── GET /api/partidos
├── GET /api/partidos/{id}              → incluye eventos y marcador
├── POST /api/partidos
├── POST /api/partidos/{id}/eventos     → agrega evento y recalcula marcador
└── DELETE /api/partidos/{id}
```

## Reto adicional

Agrega paginación (`Pageable`) y filtro por ciudad en el GET de equipos, y filtro por equipo en el GET de jugadores.

## Criterios de aceptación

- [ ] Los 5 endpoints de `EquipoController` devuelven códigos HTTP correctos
- [ ] Los 5 endpoints de `JugadorController` devuelven códigos HTTP correctos, y crear un jugador lo asocia correctamente a su equipo
- [ ] Datos inválidos retornan 400 con detalles del campo fallido (en todos los controllers)
- [ ] `TorneoController` y `ArbitroController` responden CRUD completo; inscribir/desinscribir un equipo en un torneo funciona en ambos sentidos
- [ ] `POST /api/partidos` crea un partido en 0-0, y cada `POST /api/partidos/{id}/eventos` de tipo `GOL` actualiza el marcador que devuelve `GET /api/partidos/{id}`
