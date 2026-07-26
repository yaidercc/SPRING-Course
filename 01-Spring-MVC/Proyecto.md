# Proyecto — Sección 2: Spring MVC

## Contexto

Este ya es tu proyecto `springboot-web`: tiene `User`, `UserController`, `UserRestController`, `UserDto` y una vista con Thymeleaf. Es la base sobre la que arranca el proyecto continuo del curso (DevMarket) desde la sección 3.

## Objetivo

Cerrar los temas de la sección (MVC básico, DTO, Thymeleaf, @Value/properties, redirect/forward) usando lo que ya tienes construido, sin necesidad de crear un proyecto nuevo.

## Qué construir

- Vista de listado de usuarios con `th:each` y `th:if` (condición si la lista está vacía)
- Endpoint con `@RequestParam` y otro con `@PathVariable` para buscar un usuario
- Un `application-dev.properties` adicional inyectado con `@Value` (o `@ConfigurationProperties`)
- Un método de controlador que responda con `redirect:` y otro con `forward:`

## Reto opcional

Agrega un endpoint REST que reciba un `UserDto` por POST (JSON) y lo devuelva con un campo calculado (ej. `nombreCompleto`).

## Criterios de aceptación

- [ ] La app corre en `localhost:8080` (o el puerto que definas por properties) sin errores
- [ ] El listado se ve correctamente con datos de prueba en memoria
- [ ] El endpoint POST responde 200 con el JSON esperado
