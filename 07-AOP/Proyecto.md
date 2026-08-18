# Proyecto — Sección 8: Programación Orientada a Aspectos (AOP)

## Contexto

Sigues en `ligapro`. Mueves el logging/auditoría del Service a un aspecto, sin contaminar la lógica de negocio.

Paquete nuevo: `AuditoriaAspect`, `MetricasAspect` y `PointcutsLigaPro` van en `aspect/` (ver `00-LigaPro-Estructura-Proyecto.md`).

## Pasos concretos

1. Crea `AuditoriaAspect` con `@Before` para loguear entrada de métodos.
2. Agrega `@AfterReturning` para loguear resultados.
3. Agrega `@AfterThrowing` para loguear excepciones.
4. Crea `MetricasAspect` con `@Around` para medir tiempo de ejecución.
5. Ordena los aspectos con `@Order`.
6. Extrae un `@Pointcut` reutilizable en una clase separada.

**Clases a crear:**

```
AuditoriaAspect
├── @Before
├── @AfterReturning
└── @AfterThrowing

MetricasAspect
└── @Around

PointcutsLigaPro
└── serviceMethods(): Pointcut
```

## Reto adicional

Agrega un tercer aspecto de validación simple y ordénalo con `@Order`.

## Criterios de aceptación

- [ ] CRUD del service genera logs de auditoría sin tocar el code
- [ ] Excepciones se capturan y registran
