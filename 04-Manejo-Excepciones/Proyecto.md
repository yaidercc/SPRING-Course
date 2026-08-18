# Proyecto — Sección 5: Manejo de excepciones

## Contexto

Sigues en `ligapro`. Ahora blindas el registro de equipos contra errores: equipos no encontrados, IDs mal formados, excepciones inesperadas.

Paquete nuevo: `ErrorResponse`, `EquipoNotFoundException` y `GlobalExceptionHandler` van en `exception/` (ver `00-LigaPro-Estructura-Proyecto.md`).

## Pasos concretos

1. Crea `ErrorResponse` para centralizar respuestas de error.
2. Crea `EquipoNotFoundException` personalizada.
3. Implementa `GlobalExceptionHandler` con `@ControllerAdvice`.
4. Agrega handlers para `EquipoNotFoundException`, `NumberFormatException` y otros.
5. Refactoriza `EquipoService` para devolver `Optional<Equipo>` en búsquedas, y actualiza `EquipoController` (sección 3) para que `GET /api/equipos/{id}` use `.orElseThrow(() -> new EquipoNotFoundException(id))` en vez de devolver `null`.
6. Usa Stream API para filtrar equipos por ciudad y calcular el promedio de capacidad de estadio.

**Clases a crear:**

```
ErrorResponse
├── codigo: int
├── mensaje: String
├── timestamp: LocalDateTime
└── path: String

EquipoNotFoundException extends RuntimeException
```

## Reto adicional

Agrega un handler para validaciones fallidas (`MethodArgumentNotValidException`) que devuelva qué campo falló.

## Criterios de aceptación

- [ ] Equipo inexistente devuelve JSON de error, no stacktrace
- [ ] ID no numérico devuelve mensaje claro, no 500
