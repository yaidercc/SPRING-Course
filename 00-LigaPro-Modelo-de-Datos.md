# LigaPro — Modelo de Datos de Referencia

Esta es la ficha técnica de las clases de LigaPro: qué campos tiene cada una, sus tipos, y datos de ejemplo concretos para que nunca tengas que inventarlos sobre la marcha. Cada `Proyecto.md` de las secciones 3 en adelante asume estos campos y estos datos — si un paso dice "crea `Equipo`", es esta clase.

Sección donde se define cada clase entre paréntesis.

Nota sobre los datos de ejemplo: en la sección 3 viven hardcodeados en `EquipoRepositoryMemoria`/`equipos.json`. Desde la sección 9 (cuando se pasa a MySQL) se cargan vía `src/main/resources/data.sql`, que se va ampliando en la sección 11 (Torneo, Arbitro, Partido de ejemplo) — así siempre hay datos reales para probar, aunque el `POST` para crearlos por API recién llega en la sección 12.

## Equipo (sección 3, JPA desde sección 9)

| Campo | Tipo | Notas |
|---|---|---|
| id | Long | autogenerado |
| nombre | String | |
| ciudad | String | |
| fundacion | Integer | año de fundación |
| capacidadEstadio | Integer | |
| fechaRegistro | LocalDateTime | `@PrePersist`, desde la sección 10 |

**Datos de ejemplo — repository en memoria (sección 3):**

| id | nombre | ciudad | fundacion | capacidad estadio |
|---|---|---|---|---|
| 1 | Atlético Central | Bogotá | 1985 | 12000 |
| 2 | Deportivo Norte | Barranquilla | 1990 | 8000 |
| 3 | Real Sur | Cali | 1978 | 15000 |
| 4 | Unión Oeste | Medellín | 2001 | 6000 |
| 5 | Estrella FC | Bucaramanga | 1995 | 9000 |

**Datos de ejemplo — `equipos.json` (sección 3, para la segunda implementación del repository):**

| id | nombre | ciudad | fundacion | capacidad estadio |
|---|---|---|---|---|
| 6 | Halcones FC | Pereira | 2010 | 5000 |
| 7 | Cóndor Unido | Manizales | 1988 | 7000 |
| 8 | Tigres del Valle | Cartagena | 2005 | 10000 |
| 9 | Vikingos FC | Ibagué | 1999 | 6500 |

Usar dos listas distintas (no las mismas 5 en ambos lados) es a propósito: así, cuando cambies el `@Qualifier` de `memoria` a `json`, vas a ver datos distintos y vas a confirmar con tus propios ojos que sí estás leyendo de la implementación correcta.

## Jugador (sección 3, JPA desde sección 11)

| Campo | Tipo | Notas |
|---|---|---|
| id | Long | autogenerado |
| nombre | String | |
| apellido | String | |
| dorsal | Integer | entre 1 y 99, validado desde la sección 12 (`JugadorDto`); regla adicional de portero (1 o 12) desde la sección 24 |
| posicion | String | uno de: `PORTERO`, `DEFENSA`, `MEDIOCAMPO`, `DELANTERO` |
| fechaNacimiento | LocalDate | |
| contactoEmergencia | ContactoEmergencia | campo agregado en la sección 10, activado como `@Embedded` real en la sección 11 (cuando `Jugador` pasa a ser `@Entity`) |
| equipo | Equipo | `@ManyToOne`, se agrega en la sección 11 |
| estado | String | `ACTIVO`, `LESIONADO` o `SUSPENDIDO`, desde la sección 24 |
| cualidades | List\<String\> | opcional, desde la sección 24 (ej. `"velocidad"`, `"liderazgo"`, `"potencia"`) |

**ContactoEmergencia** (`@Embeddable`, sección 10): `nombreContacto` (String), `telefono` (String), `parentesco` (String).

**Datos de ejemplo:**

| id | nombre | apellido | dorsal | posicion | equipo |
|---|---|---|---|---|---|
| 1 | Carlos | Ramírez | 9 | DELANTERO | Atlético Central |
| 2 | Santiago | Molina | 1 | PORTERO | Deportivo Norte |
| 3 | Santiago | Vega | 7 | MEDIOCAMPO | Deportivo Norte |

## EventoPartido (sección 4, JPA desde sección 11)

| Campo | Tipo | Notas |
|---|---|---|
| id | Long | autogenerado |
| equipo | Equipo | referencia (a qué equipo suma el evento) |
| jugador | Jugador | referencia |
| tipo | String | `GOL`, `TARJETA_AMARILLA` o `TARJETA_ROJA` |
| minuto | Integer | |

## Partido (sección 4, JPA desde sección 11, API REST completa desde sección 12 vía `PartidoController`)

| Campo | Tipo | Notas |
|---|---|---|
| id | Long | autogenerado |
| torneo | Torneo | `@ManyToOne` desde la sección 11 |
| equipoLocal | Equipo | |
| equipoVisitante | Equipo | |
| arbitro | Arbitro | `@ManyToOne` desde la sección 11 |
| fecha | LocalDateTime | |
| eventos | List\<EventoPartido\> | |
| golesLocal | Integer | calculado a partir de los eventos tipo `GOL` |
| golesVisitante | Integer | calculado a partir de los eventos tipo `GOL` |
| ultimaActualizacion | LocalDateTime | `@PreUpdate`, desde la sección 11 |

**Caso de ejemplo para la sección 4 (y para probar en adelante):** Atlético Central (local) vs. Deportivo Norte (visitante). Carlos Ramírez anota al minuto 23 y al minuto 67 (2 goles para Atlético Central). Santiago Vega anota al minuto 80 (1 gol para Deportivo Norte). Marcador final: 2-1. El límite de minutos de descuento se lee desde `partido.properties` (`partido.minutos-descuento-max=5`, sección 4).

## Torneo (sección 11, API REST desde sección 12 vía `TorneoController`)

| Campo | Tipo | Notas |
|---|---|---|
| id | Long | autogenerado |
| nombre | String | |
| temporada | String | ej. `"2026"` |
| fechaInicio | LocalDate | |
| fechaFin | LocalDate | |
| equipos | Set\<Equipo\> | `@ManyToMany` (inscripciones) |
| partidos | List\<Partido\> | `@OneToMany` |

**Dato de ejemplo:** Torneo "Apertura 2026", temporada 2026, del 1 de marzo al 30 de junio, con los 5 equipos de la lista en memoria inscritos.

## Arbitro (sección 11, API REST desde sección 12 vía `ArbitroController`)

| Campo | Tipo | Notas |
|---|---|---|
| id | Long | autogenerado |
| nombre | String | |
| licencia | String | número de licencia |

**Dato de ejemplo:** Jorge Salazar, licencia `LIC-4471`.

## Usuario y Rol (sección 13)

**Rol**: `id` (Long), `nombre` (String — `"ADMIN"`, `"ARBITRO"` o `"PUBLICO"`).

**Usuario**: `id` (Long), `username` (String), `password` (String, hash BCrypt), `roles` (Set\<Rol\>, `@ManyToMany`).

- `ADMIN`: crea/edita/borra equipos, jugadores y torneos.
- `ARBITRO`: registra eventos de partido (goles, tarjetas) y cierra el marcador.
- `PUBLICO`: solo lectura (ver equipos, tabla de posiciones, resultados).

**Datos de ejemplo:**

| username | password (sin encriptar, para probar en Postman) | rol |
|---|---|---|
| admin | Admin123* | ADMIN |
| arbitro1 | Arbitro123* | ARBITRO |
| hincha1 | Hincha123* | PUBLICO |

## PerfilJugador (sección 11, opcional 1:1 con Jugador)

| Campo | Tipo | Notas |
|---|---|---|
| id | Long | autogenerado |
| jugador | Jugador | `@OneToOne` |
| bio | String | opcional |
| fotoUrl | String | opcional, ruta del archivo subido |
