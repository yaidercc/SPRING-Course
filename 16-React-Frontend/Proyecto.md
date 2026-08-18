# Proyecto — Sección 17: React: Frontend App

## Contexto

Arranca el primer frontend: React. Creas la interfaz de administración de equipos, con datos mock. Se conecta al backend real en la siguiente sección.

## Pasos concretos

1. Crea `ligapro-frontend` con Vite o CRA.
2. Practica `useState` con un contador simple.
3. Crea `EquipoList.jsx` y `EquipoItem.jsx` con los 5 equipos de ejemplo en mock.
4. Agrega `useEffect` que simule una carga con delay.
5. Crea `EquipoForm.jsx` controlado (nombre, ciudad, fundación, capacidad de estadio).
6. Implementa agregar, editar y eliminar equipos sobre el estado local.
7. Valida los props con `prop-types`.
8. Agrega Bootstrap.

**Componentes a crear:**

```
EquipoList
├── estado: equipos[]
├── handleAdd()
├── handleEdit()
└── handleDelete()

EquipoForm
├── estado: form data
└── onSubmit()

EquipoItem
└── props: equipo, onEdit, onDelete
```

## Reto adicional

Agrega un filtro por ciudad que refiltre el listado con un `useEffect`.

## Criterios de aceptación

- [ ] Agregar, editar y eliminar equipos funciona con datos mock
