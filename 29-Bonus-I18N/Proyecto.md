# Proyecto — Sección 30: Bonus track: Multilenguaje I18N

## Contexto

Bonus sobre `ligapro`. El panel soporta español e inglés. Traduces menús, labels del formulario, mensajes de validación.

## Pasos concretos

1. Crea `messages.properties` (español) y `messages_en.properties` (inglés).
2. Configura `LocaleResolver` y un interceptor para cambio de idioma.
3. Agrega selector de idioma en la vista.
4. Traduce al menos 5 etiquetas en cada idioma (ej. "Equipo"/"Team", "Jugador"/"Player", "Torneo"/"Tournament").

## Reto adicional

Traduce también los mensajes de validación y de error.

## Criterios de aceptación

- [ ] Cambiar idioma actualiza los textos sin reiniciar
