# LigaPro — Estructura de Paquetes

Esta es la convención de organización de carpetas (paquetes) para `ligapro`, para que la sigas desde la sección 3 y no termines con todo en un solo paquete. Es la misma idea detrás de por qué existen `Controller`, `Service` y `Repository` como conceptos separados: cada paquete tiene una sola responsabilidad, y las dependencias solo van en un sentido.

## La regla de una sola vía

```
Controller  →  Service  →  Repository  →  (memoria / JSON / BD)
```

El `Controller` nunca debería llamar directo a un `Repository`, ni el `Repository` debería saber nada de HTTP. Si en algún punto sientes la tentación de saltarte una capa, es señal de que algo está mal ubicado.

## Paquetes y en qué sección aparece cada uno

```
dev.yaidercc.ligapro
├── LigaproApplication.java
│
├── controller/       (sección 3)  → @RestController: EquipoController, JugadorController...
├── service/          (sección 3)  → @Service: EquipoService...
├── repository/       (sección 3)  → interfaces + implementaciones: EquipoRepository...
├── model/            (sección 3)  → clases del dominio: Equipo, Jugador (@Entity desde sección 9/11)
├── config/           (sección 3)  → clases @Configuration: beans manuales, segunda variante de EquipoService
│
├── exception/        (sección 5)  → ErrorResponse, EquipoNotFoundException, GlobalExceptionHandler
├── interceptor/       (sección 6) → HandlerInterceptor: TiempoTranscurridoInterceptor, HorarioInterceptor
├── aspect/            (sección 8) → @Aspect: AuditoriaAspect, MetricasAspect, PointcutsLigaPro
├── dto/               (sección 12) → objetos de entrada/salida con validación: EquipoDto, JugadorDto...
└── security/          (sección 13) → JwtAuthenticationFilter, JwtValidationFilter, config de seguridad
```

No hace falta crear las carpetas vacías por adelantado — cada una aparece la primera vez que una clase de ese tipo entra al proyecto.

## Dos convenciones a tener en cuenta

**Los nombres de paquete siempre van en minúscula** (`model`, no `Model`). Las clases sí llevan mayúscula inicial (`Equipo.java`), los paquetes nunca. Es la convención estándar de Java — no rompe la compilación si no la sigues, pero cualquier linter o revisor de código lo va a marcar.

**Los nombres de clase de este proyecto están en español**, para que coincidan con `00-LigaPro-Modelo-de-Datos.md` y con los pasos de cada `Proyecto.md` (`Equipo`, no `Team`; `EquipoRepository`, no `ITeamRepository`). Si prefieres mantener tu código en inglés es válido, pero vas a tener que traducir mentalmente cada instrucción — mejor decidirlo a propósito.
