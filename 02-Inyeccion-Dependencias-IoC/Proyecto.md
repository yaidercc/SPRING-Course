# Proyecto — Sección 3: Inyección de Dependencias (IoC)

## Contexto

Arranca LigaPro aquí: un proyecto Maven nuevo con Spring Boot, que vas a extender hasta la sección 21. En esta sección todo vive en memoria, sin base de datos.

Organiza las clases en paquetes desde ya (ver `00-LigaPro-Estructura-Proyecto.md`): `EquipoController` va en `controller/`, `EquipoService` en `service/`, `EquipoRepository`/`EquipoRepositoryMemoria`/`EquipoRepositoryJson` en `repository/`, `Equipo`/`Jugador` en `model/`, y la clase `@Configuration` del paso 11 en `config/`.

## Pasos concretos

1. Crea el proyecto `ligapro` (Maven, Spring Boot).
2. Crea la clase `Equipo` con los atributos del diagrama de abajo.
3. Crea la interfaz `EquipoRepository` con los métodos `findById` y `findAll`.
4. Crea `EquipoRepositoryMemoria`, que implementa `EquipoRepository` devolviendo una lista fija de equipos escrita en el propio código.
5. Crea `EquipoRepositoryJson`, que implementa `EquipoRepository` leyendo los equipos desde un archivo `equipos.json`.
6. Marca una de las dos implementaciones con `@Primary`, y usa `@Qualifier` para poder elegir la otra manualmente.
7. Crea `EquipoService`, que recibe `EquipoRepository` por constructor y expone `listar()` y `buscarPorId()`.
8. Crea la clase `Jugador` con los atributos del diagrama de abajo — todavía como clase Java normal, sin `@Entity` (eso llega en la sección 11). Con eso, crea `ConvocatoriaActual`, un componente con `@RequestScope` que acumula los `Jugador` convocados mientras se arma la lista de un partido.
9. Crea `PreferenciasAficionado`, un componente con `@SessionScope` (por ejemplo con el `equipoFavorito`).
10. Agrega un valor de configuración (por ejemplo el cupo máximo de convocados) en `application.properties`, e inyéctalo con `@Value` en `EquipoService`.
11. Crea una clase `@Configuration` con un método `@Bean` que registre una segunda variante de `EquipoService`, por ejemplo un bean `equipoServiceOrdenado` que devuelva los equipos ordenados por nombre (para poder sobreescribir `listar()` en una subclase anónima dentro del método `@Bean`, ni `EquipoService` ni `listar()` pueden ser `final`). **Ojo:** esto deja dos beans del tipo `EquipoService` en el contexto, así que marca el `@Service` original con `@Primary` (para que siga siendo el que se inyecta en todos lados por defecto) y usa `@Qualifier("equipoServiceOrdenado")` en el único punto donde necesites el segundo — si no haces esto, la app no arranca (`NoUniqueBeanDefinitionException`).
12. Crea `EquipoController` (`@RestController`, bajo `/api/equipos`) para poder probar todo lo anterior desde Postman/navegador en vez de solo por código: `GET /api/equipos` (usa `listar()`), `GET /api/equipos/{id}` (usa `buscarPorId()`), `GET /api/equipos/ordenados` (usa el bean `equipoServiceOrdenado` vía `@Qualifier` — es la única forma de comprobar que el segundo bean del paso 11 realmente existe y funciona), `GET /api/equipos/convocatoria` (agrega un `Jugador` de prueba a `ConvocatoriaActual` y devuelve la lista actual — sirve para verificar el `@RequestScope`), y `GET /api/equipos/preferencias` (lee/setea `equipoFavorito` en `PreferenciasAficionado` — sirve para verificar el `@SessionScope`). Esta será la base del CRUD completo que se termina de construir en la sección 12.

**Clases a crear:**

```
Equipo
├── id: Long
├── nombre: String
├── ciudad: String
├── fundacion: Integer
└── capacidadEstadio: Integer

EquipoRepository (interface)
├── findById(Long): Equipo
└── findAll(): List<Equipo>

EquipoRepositoryMemoria implements EquipoRepository
EquipoRepositoryJson implements EquipoRepository

EquipoService
├── repository: EquipoRepository (inyectado por constructor)
├── listar(): List<Equipo>
└── buscarPorId(Long): Equipo

Jugador
├── id: Long
├── nombre: String
├── apellido: String
├── dorsal: Integer
├── posicion: String
└── fechaNacimiento: LocalDate

ConvocatoriaActual (@RequestScope)
└── jugadores: List<Jugador>

PreferenciasAficionado (@SessionScope)
└── equipoFavorito: String

EquipoController (@RestController, /api/equipos)
├── GET /api/equipos               → listar()
├── GET /api/equipos/{id}          → buscarPorId()
├── GET /api/equipos/ordenados     → prueba el bean equipoServiceOrdenado (@Qualifier)
├── GET /api/equipos/convocatoria  → prueba ConvocatoriaActual (@RequestScope)
└── GET /api/equipos/preferencias  → prueba PreferenciasAficionado (@SessionScope)
```

## Reto adicional

Implementa una convocatoria real con `@SessionScope` que acumule `Jugador` durante toda la sesión mientras el entrenador arma la lista.

## Criterios de aceptación

- [ ] Cambiar entre `EquipoRepositoryMemoria` y `EquipoRepositoryJson` solo requiere tocar el `@Qualifier`, no el service
- [ ] `EquipoService` nunca crea instancias con `new`, todo inyectado
- [ ] La app arranca sin error de bean ambiguo pese a tener dos beans `EquipoService` (gracias a `@Primary`/`@Qualifier`); `GET /api/equipos/ordenados` devuelve los equipos en un orden distinto al de `GET /api/equipos`
- [ ] Haciendo dos requests seguidos a `/api/equipos/convocatoria` desde Postman, la lista se reinicia (`@RequestScope`); haciendo dos requests con la misma sesión a `/api/equipos/preferencias`, el valor persiste (`@SessionScope`)
