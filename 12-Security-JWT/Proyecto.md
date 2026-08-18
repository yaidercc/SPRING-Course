# Proyecto — Sección 13: Backend Users Spring Security JWT

## Contexto

Sigues en `ligapro`. Agrégale login con JWT y roles: `ADMIN` crea/edita/borra equipos, jugadores, torneos y árbitros; `ARBITRO` (además de `ADMIN`) puede crear partidos y registrar sus eventos; `PUBLICO` solo consulta.

Paquete nuevo: `JwtAuthenticationFilter`, `JwtValidationFilter`, `UserDetailsServiceImpl` y la config de seguridad van en `security/`; `Usuario`/`Rol` van en `model/` junto al resto de entities (ver `00-LigaPro-Estructura-Proyecto.md`).

## Pasos concretos

1. Crea `Usuario` y `Rol` con relación `@ManyToMany`.
2. Implementa `UsuarioService` con lógica de registro y encriptación BCrypt.
3. Crea `AuthController` con endpoint `/register`.
4. Implementa `UserDetailsServiceImpl`.
5. Crea `JwtAuthenticationFilter` que valida credenciales y genera el token.
6. Implementa `JwtValidationFilter` que valida tokens en requests.
7. Define reglas de seguridad: todos los `GET` (`/api/equipos`, `/api/jugadores`, `/api/torneos`, `/api/arbitros`, `/api/partidos`) públicos (`PUBLICO` y superiores); crear/editar/borrar equipos, jugadores, torneos o árbitros solo `ADMIN`; `POST /api/partidos/**` (crear partido y registrar sus eventos) `ADMIN` o `ARBITRO`; `DELETE /api/partidos/{id}` solo `ADMIN`.
8. Aplica también la regla de rol `ADMIN` a `AdminEquipoController` (`/api/admin/equipos`, sección 7): hoy solo lo protege el horario laboral, así que un `PUBLICO` sin loguearse podría escribir ahí en horario de oficina. De aquí en adelante debe exigir horario laboral **y** rol `ADMIN` a la vez.
9. Configura CORS para aceptar clientes desde otros orígenes.

**Clases a crear:**

```
Rol
├── id: Long
└── nombre: String (ADMIN, ARBITRO, PUBLICO)

Usuario
├── id: Long
├── username: String
├── password: String (hash BCrypt)
└── roles: Set<Rol>

JwtAuthenticationFilter
└── successfulAuthentication()

JwtValidationFilter
└── doFilterInternal()
```

## Reto adicional

Agrega endpoint `/me` protegido que devuelva datos del usuario autenticado.

## Criterios de aceptación

- [ ] Login exitoso devuelve JWT válido; login fallido devuelve 401
- [ ] `PUBLICO` que intenta crear un equipo, jugador, torneo o árbitro recibe 403
- [ ] `ARBITRO` puede crear un partido y registrar sus eventos, pero no crear equipos, torneos o árbitros, ni borrar un partido
- [ ] `AdminEquipoController` rechaza tanto a quien no tiene rol `ADMIN` como a quien entra fuera de horario laboral
