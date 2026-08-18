# Proyecto — Sección 4: Inyección de Dependencias: Ejemplo Factura

## Contexto

Sigues en `ligapro`. El ejercicio de "Factura" del curso lo adaptas aquí como el módulo de partidos: arman un partido con eventos (goles) y calculan el marcador. Todo con inyección de dependencias. `Jugador` ya existe desde la sección 3; aquí lo usas como referencia dentro de `EventoPartido` y creas las clases nuevas del módulo: `EventoPartido` y `Partido`.

## Pasos concretos

1. Crea `EventoPartido` y `Partido` en un paquete `partido` (`Jugador` ya existe desde la sección 3 — muévelo a este mismo paquete si quieres, pero no lo recrees).
2. Lee el límite de minutos de descuento desde `partido.properties` con `@Value` (`partido.minutos-descuento-max`).
3. Registra un par de `EventoPartido` de ejemplo como beans en una clase `@Configuration`.
4. Crea un controlador que arme y devuelva un partido de ejemplo (usa los datos del caso de ejemplo del Modelo de Datos: Atlético Central vs. Deportivo Norte).
5. Implementa el cálculo del marcador (`calcularMarcador()`: cuenta eventos tipo `GOL` por equipo).
6. Agrega `@PostConstruct` y `@PreDestroy` para loguear ciclo de vida del bean que arma el partido.
7. Prueba `Partido` con scope `singleton` vs `prototype` y documenta la diferencia.

**Clases a crear:**

```
Jugador (ya existe, sección 3 — no se recrea, solo se referencia)

EventoPartido
├── id: Long
├── equipo: Equipo
├── jugador: Jugador
├── tipo: String (GOL, TARJETA_AMARILLA, TARJETA_ROJA)
└── minuto: Integer

Partido
├── id: Long
├── equipoLocal: Equipo
├── equipoVisitante: Equipo
├── fecha: LocalDateTime
├── eventos: List<EventoPartido>
├── golesLocal: Integer
└── golesVisitante: Integer
    └── método calcularMarcador()
```

## Reto adicional

Agrega una bonificación configurable por properties (por ejemplo, un evento extra si el partido está marcado como "clásico") que se refleje en el marcador final calculado.

## Criterios de aceptación

- [ ] El marcador se calcula correctamente contando los eventos tipo `GOL` de cada equipo
- [ ] Los logs de `@PostConstruct` y `@PreDestroy` aparecen en orden
