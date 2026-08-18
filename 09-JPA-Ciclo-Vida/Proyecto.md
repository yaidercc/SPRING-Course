# Proyecto — Sección 10: JPA e Hibernate — Eventos Ciclo de vida

## Contexto

Sigues en `ligapro`. Practicas callbacks del ciclo de vida de entities y objetos embebidos.

## Pasos concretos

1. Agrega `fechaRegistro` (LocalDateTime) a `Equipo` con `@PrePersist`.
2. Agrega `@PostLoad` en `Equipo` para loguear cuando se carga desde la BD.
3. Crea `ContactoEmergencia` como `@Embeddable` (nombreContacto, telefono, parentesco).
4. Agrega `ContactoEmergencia` como `@Embedded` en `Jugador` (aunque `Jugador` todavía no es `@Entity` — eso pasa en la siguiente sección; por ahora déjalo como campo normal de la clase).

**Clases a crear:**

```
ContactoEmergencia
├── nombreContacto: String
├── telefono: String
└── parentesco: String

Equipo (se modifica)
├── (campos anteriores)
└── fechaRegistro: LocalDateTime (con @PrePersist)

Jugador (se modifica)
├── (campos anteriores)
└── contactoEmergencia: ContactoEmergencia (@Embedded, se activa como tal en la sección 11)
```

## Reto adicional

Agrega `@PreUpdate` en `Equipo` que registre automáticamente la fecha de última modificación.

## Criterios de aceptación

- [ ] Los logs de `@PrePersist` y `@PostLoad` aparecen correctamente
- [ ] `Equipo` guarda `fechaRegistro` automáticamente al crearse
