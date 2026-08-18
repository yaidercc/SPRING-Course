# Proyecto — Sección 27: Bonus track: Spring Mvc, Data Jpa, Thymeleaf, Ejemplo CRUD de jugadores

## Contexto

Bonus grande sobre `ligapro`. Armas un CRUD completo de `Jugador` (que ya tienes como entity desde la sección 11) con listado paginado, formularios validados y foto de perfil.

## Pasos concretos

1. Crea controlador y vistas para listar jugadores.
2. Crea formulario de alta con validación.
3. Implementa editar y eliminar jugador.
4. Agrega paginador al listado.
5. Implementa upload de imagen de perfil: guarda el archivo en disco y persiste la ruta en el campo `fotoUrl` de `PerfilJugador` (sección 11).
6. Muestra la foto en el listado y en el detalle.

**Clase a modificar:**

```
PerfilJugador (ya existe, sección 11)
└── fotoUrl: String (aquí guardas la ruta del archivo subido)
```

## Reto adicional

Agrega búsqueda/filtro por equipo en el listado paginado.

## Criterios de aceptación

- [ ] El CRUD de jugadores funciona con datos persistidos en MySQL
- [ ] La foto de perfil se sube y se ve en el listado
