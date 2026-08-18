# Proyecto — Sección 20: Angular: Frontend App

## Contexto

Arranca el segundo frontend: Angular. Reconstruyes la misma interfaz de React, pero con Angular, con datos mock primero.

## Pasos concretos

1. Crea `ligapro-frontend-ng` con Angular CLI.
2. Define la interfaz `Equipo` (`id`, `nombre`, `ciudad`, `fundacion`, `capacidadEstadio`).
3. Crea `EquipoService` con métodos para obtener/crear/actualizar/eliminar.
4. Crea `EquipoComponent` con listado de los 5 equipos mock.
5. Crea `EquipoFormComponent` con reactive forms.
6. Implementa agregar, editar y eliminar sobre el estado local.
7. Agrega validaciones al formulario.
8. Agrega Bootstrap.

**Servicios y componentes:**

```
EquipoService
├── getEquipos(): Observable<Equipo[]>
├── crearEquipo(): Observable<Equipo>
├── actualizarEquipo(): Observable<Equipo>
└── eliminarEquipo(): Observable<void>

EquipoComponent
└── equipoList: Equipo[]

EquipoFormComponent
└── form: FormGroup
```

## Reto adicional

Agrega un filtro por ciudad usando `combineLatest` o `switchMap` de RxJS.

## Criterios de aceptación

- [ ] Agregar, editar y eliminar equipos funciona con datos mock
