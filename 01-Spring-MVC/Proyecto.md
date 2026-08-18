# Proyecto — Sección 2: Spring MVC

## Contexto

Este es tu proyecto `springboot-web`, aparte de LigaPro. Aquí terminas de aplicar lo que enseña la sección: pasar datos a una vista con Thymeleaf, leer parámetros desde la URL, trabajar con archivos de configuración, y devolver/recibir JSON desde un controlador REST.

Estas son las clases que ya tienes (no las creas de nuevo, ya existen en tu proyecto):

```
User (ya existe)
├── name: String
├── lastname: String
└── email: String (puede ser null)

UserDto (ya existe, con un bug)
├── title: String
├── name: String
└── lastname: String
```

## Pasos concretos

1. Crea la vista que te falta: que muestre un título y recorra la lista de usuarios mostrando `name`, `lastname` y `email` (si `email` es null, que diga "sin email").
2. Arregla el bug de `UserDto`: cuando lo construyes a partir de un `User`, ahora mismo solo copia `title` — corrígelo para que también copie `name` y `lastname`.
3. Agrupa tus rutas de usuarios bajo un mismo prefijo (por ejemplo `/usuarios`).
4. Agrega una forma de buscar usuarios por `name` usando un parámetro en la URL, y otra variante que reciba `name` y `lastname` a la vez.
5. Agrega una ruta que reciba `lastname` directamente como parte de la URL y te devuelva el usuario que coincida.
6. En algún método del controlador, recibe el objeto de la petición HTTP y deja un log con la URL y el método que se usó.
7. Crea un endpoint que reciba un `UserDto` en JSON (por POST) y te lo devuelva agregando un dato calculado: `nombreCompleto` (`name` + `lastname`).
8. Crea un archivo de configuración aparte con un par de valores propios e inyéctalos con `@Value`; prueba también inyectar uno calculado con una expresión, y otro que sea un mapa de valores.
9. En vez de inyectar un valor con `@Value`, prueba leerlo desde el objeto `Environment` de Spring.
10. Agrega un método que, después de "guardar" algo, te redirija a otra página, y otro que reenvíe la petición internamente hacia una vista distinta.
11. Revisa tus enlaces en la vista: que usen la sintaxis de Thymeleaf para construir la URL.
12. Corre el proyecto desde la terminal y genera el jar final.

## Reto adicional

Agrégale un campo `id` (Long) a `User`, y úsalo para buscar en vez de `lastname`.

## Criterios de aceptación

- [ ] La vista de listado existe y muestra bien a los tres usuarios de ejemplo (con sus campos `name`, `lastname`, `email`)
- [ ] `UserDto` ya no pierde `name` ni `lastname` al construirse
- [ ] El endpoint que recibe datos por POST responde bien y devuelve `nombreCompleto`
