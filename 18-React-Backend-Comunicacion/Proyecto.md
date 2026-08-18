# Proyecto — Sección 19: Comunicación entre Frontend React y Backend Spring

## Contexto

Sigues en `ligapro-frontend`. Lo conectas al backend real `ligapro-data-rest` de la sección anterior.

## Pasos concretos

1. Crea `equipoService.js` con métodos GET, POST, PUT, DELETE contra `ligapro-data-rest`.
2. Reemplaza el mock de `EquipoList` con llamadas reales usando `useEffect`.
3. Conecta el formulario de agregar/editar a las llamadas POST/PUT.
4. Conecta el botón de eliminar a la llamada DELETE.

## Reto adicional

Si quieres practicar seguridad completa, apunta contra `ligapro` (sección 13) en vez de `ligapro-data-rest`, y agrega un login.

## Criterios de aceptación

- [ ] El CRUD completo funciona de punta a punta: React → API → BD
