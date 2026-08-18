# Proyecto — Sección 6: Interceptores HTTP

## Contexto

Sigues en `ligapro`. Mides tiempo de respuesta de endpoints con un interceptor.

Paquete nuevo: `TiempoTranscurridoInterceptor` va en `interceptor/` (ver `00-LigaPro-Estructura-Proyecto.md`).

## Pasos concretos

1. Implementa `TiempoTranscurridoInterceptor` para medir duración de requests.
2. Registra el interceptor en `WebMvcConfigurer.addInterceptors()`.
3. Agrega `GET /api/equipos/health` a `EquipoController` (sección 3) que devuelva un string fijo tipo `"OK"` — la usas en el paso siguiente como ruta excluida.
4. Configura patrones: incluye `/api/equipos/**`, excluye `/api/equipos/health`.
5. Crea una ruta donde el interceptor retorna `false` para bloquear el acceso.

**Clases a crear:**

```
TiempoTranscurridoInterceptor implements HandlerInterceptor
├── preHandle()
└── afterCompletion()
```

## Reto adicional

Guarda métricas en memoria y expón un endpoint `/metrics` con promedios de tiempo por ruta.

## Criterios de aceptación

- [ ] Los logs muestran tiempos coherentes
- [ ] Rutas excluidas no generan log
