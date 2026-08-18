# Proyecto — Sección 26: Bonus track: Interceptores HTTP

## Contexto

Bonus sobre `ligapro`. Reaplicás los interceptores de las secciones 6-7, ahora sobre las vistas web en vez de solo sobre el API.

## Pasos concretos

1. Adapta `TiempoTranscurridoInterceptor` (sección 6) para las vistas Thymeleaf.
2. Adapta `HorarioInterceptor` (sección 7) para las rutas `/admin/**` del panel web.
3. Verifica que midan/restrinjan correctamente.

## Reto adicional

Muestra el tiempo de carga como comentario HTML en la vista (visible solo en el código fuente).

## Criterios de aceptación

- [ ] Los interceptores funcionan igual que antes, ahora sobre vistas
