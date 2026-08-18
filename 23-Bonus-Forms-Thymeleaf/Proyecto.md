# Proyecto — Sección 24: Bonus track: Forms con Thymeleaf

## Contexto

Bonus sobre `ligapro`. Construyes formularios reales con Thymeleaf y validación para registrar jugadores.

## Pasos concretos

1. En `ligapro`, crea un formulario con inputs para `nombre`, `apellido`, `dorsal`, `fechaNacimiento` y equipo (elegido de una lista).
2. Agrega validación con anotaciones (`@NotBlank`, `@Positive`) y muestra los errores en la misma vista.
3. Agrega un `select` con las posiciones: PORTERO, DEFENSA, MEDIOCAMPO, DELANTERO.
4. Agrega checkboxes para `cualidades` (velocidad, liderazgo, potencia).
5. Agrega validación personalizada: si posición es PORTERO, el dorsal debe ser 1 o 12.
6. Agrega un radio para "estado" (activo/lesionado/suspendido).
7. Estilos con Bootstrap.

**Clases a modificar:**

```
Jugador (se agrega)
├── estado: String (ACTIVO, LESIONADO, SUSPENDIDO)
└── cualidades: List<String>
```

## Reto adicional

Agrega un campo para subir imagen (foto del jugador), guardándola en `PerfilJugador.fotoUrl`.

## Criterios de aceptación

- [ ] El formulario valida correctamente y muestra errores sin perder datos
