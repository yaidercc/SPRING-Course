# Proyecto — Sección 28: Bonus track: Desarrollando una Planilla de Partido + Spring MVC + JPA + jQuery

## Contexto

Bonus grande sobre `ligapro`. Completas el módulo de partidos: armar un partido eligiendo equipos, agregar eventos (goles/tarjetas) con autocomplete de jugadores, guardar todo y ver el detalle. Reutiliza las entities de la sección 11, no crea nada nuevo en el modelo de datos.

## Pasos concretos

1. Revisa que las entities de la sección 11 (Equipo, Jugador, Torneo, Partido, EventoPartido, Arbitro) sigan siendo válidas.
2. Crea `PartidoController` con vista para armar un partido (elegir torneo, equipo local, equipo visitante, árbitro).
3. Implementa autocomplete de jugadores (filtrado por equipo) con jQuery.
4. Implementa guardado del partido completo (equipos + eventos) en una operación transaccional.
5. Crea vista de detalle de un partido ya guardado, con el marcador y la lista de eventos.
6. Implementa eliminar partido.

## Reto adicional

Muestra el marcador actualizándose en vivo con jQuery a medida que agregas eventos, antes de guardar.

## Criterios de aceptación

- [ ] Crear un partido con varios eventos persiste correctamente
- [ ] El detalle muestra el marcador correcto
