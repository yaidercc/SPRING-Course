# Proyecto — Sección 15: Deploy Amazon Web Services (AWS)

## Contexto

Tomas tu `ligapro` de la sección 13 (con seguridad) y lo subes a la nube: EC2 + RDS.

## Pasos concretos

1. Antes de desplegar, corre el jar en local contra MySQL sin errores.
2. Crea la BD en Amazon RDS.
3. Lanza una instancia EC2 (t2.micro).
4. Conéctate por SSH.
5. Instala Amazon Corretto JDK.
6. Sube y corre el jar de `ligapro`.
7. Prueba login + CRUD de equipos, jugadores, torneos, árbitros y partidos desde Postman contra la IP pública.
8. Limpia recursos AWS cuando termines.

## Reto adicional

Usa variables de entorno en EC2 para las credenciales de RDS en vez de dejarlas en el jar.

## Criterios de aceptación

- [ ] El API responde correctamente desde la IP pública de EC2
- [ ] Eliminaste los recursos para no generar costos
