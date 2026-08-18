# Proyecto — Sección 11: JPA e Hibernate - Asociaciones

## Contexto

Sigues en `ligapro`. Conectas todo el dominio: Equipo → Jugadores, Torneo → Equipos, Partido → Eventos. Esta es la sección donde el proyecto pasa de tener clases sueltas a tener un modelo relacional completo.

## Pasos concretos

1. Convierte `Jugador` en `@Entity`. Agrega `@ManyToOne Equipo` con `@JoinColumn`, y activa `contactoEmergencia` como `@Embedded` de verdad (de la sección 10).
2. Agrega el lado inverso en `Equipo`: `@OneToMany(mappedBy="equipo") List<Jugador> jugadores`.
3. Implementa la eliminación de jugadores dependientes al borrar un equipo (cascade).
4. Crea métodos `addJugador`/`removeJugador` en `Equipo` para sincronizar ambos lados.
5. Crea `PerfilJugador` como `@OneToOne` con `Jugador`.
6. Crea `Torneo` (nueva entity) con `@ManyToMany Set<Equipo> equipos` (inscripciones) y su lado inverso en `Equipo`.
7. Crea `Arbitro` (nueva entity, simple).
8. Convierte `Partido` en `@Entity`: agrega `@ManyToOne Torneo`, `@ManyToOne Equipo equipoLocal`, `@ManyToOne Equipo equipoVisitante` y `@ManyToOne Arbitro`.
9. Convierte `EventoPartido` en `@Entity`: agrega `@ManyToOne Partido`, `@ManyToOne Jugador` y `@ManyToOne Equipo`.
10. En `Partido`, agrega `@OneToMany List<EventoPartido> eventos` con cascade, y recalcula `golesLocal`/`golesVisitante` al agregar un evento.
11. Agrega `@PreUpdate` en `Partido` para `ultimaActualizacion`.
12. Implementa eliminación de eventos dependientes al borrar un partido.
13. Amplía tu `data.sql` (sección 9) con: el torneo "Apertura 2026" con los 5 equipos en memoria inscritos, el árbitro Jorge Salazar, y el partido de ejemplo completo del Modelo de Datos (Atlético Central vs. Deportivo Norte, con sus 3 eventos de gol). Así, apenas terminas de construir las relaciones, ya tienes datos reales para consultarlas — sin depender de que exista un controller todavía (los de Torneo/Árbitro/Partido llegan en la sección 12).

**Clases a crear/modificar:**

```
PerfilJugador
├── id: Long
├── jugador: Jugador (@OneToOne)
├── bio: String
└── fotoUrl: String

Torneo
├── id: Long
├── nombre: String
├── temporada: String
├── fechaInicio: LocalDate
├── fechaFin: LocalDate
├── equipos: Set<Equipo> (@ManyToMany)
└── partidos: List<Partido> (@OneToMany)

Arbitro
├── id: Long
├── nombre: String
└── licencia: String

Partido (se modifica)
├── torneo: Torneo (@ManyToOne)
├── equipoLocal / equipoVisitante: Equipo (@ManyToOne)
├── arbitro: Arbitro (@ManyToOne)
├── eventos: List<EventoPartido> (@OneToMany con cascade)
└── ultimaActualizacion: LocalDateTime (@PreUpdate)

EventoPartido (se modifica)
├── partido: Partido (@ManyToOne)
├── jugador: Jugador (@ManyToOne)
└── equipo: Equipo (@ManyToOne)

Equipo (se modifica)
├── jugadores: List<Jugador> (@OneToMany bidireccional)
│   └── métodos addJugador/removeJugador
└── torneos: Set<Torneo> (@ManyToMany, lado inverso)
```

## Reto adicional

Optimiza la creación de un partido completo (equipos + eventos) con métodos encadenados.

## Criterios de aceptación

- [ ] Crear un partido con varios eventos persiste correctamente y actualiza el marcador
- [ ] Eliminar un equipo no deja jugadores huérfanos en la BD
- [ ] Inscribir un equipo en un torneo (y viceversa) funciona en ambos sentidos
- [ ] Al arrancar la app ya existen el torneo, el árbitro y el partido de ejemplo cargados (gracias a `data.sql`), con el marcador 2-1 calculado correctamente
