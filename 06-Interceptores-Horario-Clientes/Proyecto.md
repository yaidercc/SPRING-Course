# Proyecto — Sección 7: Interceptores HTTP Horario de acceso a clientes

## Contexto

Sigues en `ligapro`. El panel admin solo está disponible en horario laboral.

## Pasos concretos

1. Crea `AdminEquipoController` con POST/PUT/DELETE bajo `/api/admin/equipos`.
2. Implementa `HorarioInterceptor` que verifica si estamos dentro del horario (ej. 8am-6pm).
3. Retorna 403 fuera de horario con un mensaje explicativo.
4. Registra el interceptor solo sobre `/api/admin/**`.

**Clases a crear:**

```
HorarioInterceptor implements HandlerInterceptor
├── horaInicio: int
├── horaFin: int
└── preHandle()
```

## Reto adicional

Hazlo configurable por `application.properties` en vez de hardcodeado.

## Criterios de aceptación

- [ ] Fuera de horario `/api/admin/**` responde 403
- [ ] Dentro de horario funciona normal
