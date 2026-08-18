# Proyecto — Sección 29: Bonus track: Spring Security

## Contexto

Bonus sobre `ligapro`. Proteges el panel web con login clásico (formulario + sesión), no JWT. Usa las entities `Usuario`/`Rol` de la sección 13.

## Pasos concretos

1. Configura Spring Security básico.
2. Crea una vista de login personalizada.
3. En un controlador, obtén los datos del usuario autenticado.
4. Conecta la autenticación a las entities `Usuario`/`Rol` en MySQL.

## Reto adicional

Restringe partes del menú según el rol del usuario (solo `ADMIN` ve "Eliminar equipo"; `ARBITRO` ve "Registrar evento").

## Criterios de aceptación

- [ ] Usuario sin sesión es redirigido al login
- [ ] Los roles determinan correctamente qué puede hacer cada uno
