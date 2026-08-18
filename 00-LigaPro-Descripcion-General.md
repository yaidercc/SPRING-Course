# LigaPro — Descripción General del Proyecto

Este documento explica, en palabras simples, qué es LigaPro y para qué sirve. No tiene código ni pasos técnicos — esos están en el `Proyecto.md` de cada carpeta de sección. Esto es solo para que tengas claro el panorama completo antes de empezar.

## El problema

Un curso de Spring de 32 secciones y más de 300 clases enseña muchísimos temas: inyección de dependencias, manejo de errores, bases de datos, seguridad, despliegue en la nube, dos frameworks de frontend distintos, entre otros. El riesgo de seguir un curso así es que cada tema se quede aislado: ves la clase, escribes un ejemplo suelto para practicarlo, y a la semana siguiente ya no recuerdas cómo se conectaba con lo anterior. Terminas coleccionando trucos sueltos en vez de entender cómo se construye una aplicación real de principio a fin.

Para evitar eso, en vez de hacer un ejercicio desconectado por cada sección, vas a construir un solo sistema que crece sección a sección. Cada tema nuevo del curso se convierte en una pieza que se agrega a algo que ya existe, no en un ejercicio que se hace y se olvida. Así, cuando termines el curso, no solo vas a haber "visto" cada tema — vas a tener una aplicación completa que tú mismo construiste, con un dominio lo bastante interesante como para mostrarlo en un portafolio.

## Alcance

Qué SÍ incluye este proyecto:

- Un backend en Spring Boot que crece desde lo más simple (clases en memoria) hasta tener base de datos real, manejo de errores, seguridad con login y roles, y estar desplegado en la nube.
- Dos frontends distintos (uno en React y otro en Angular) que consumen ese backend, para que compares ambos enfoques con el mismo caso de uso.
- Ejercicios bonus que refuerzan los mismos temas con vistas web tradicionales (formularios, páginas de error, multilenguaje, exportar información a PDF/Excel/CSV/XML).

Qué NO incluye (y no hace falta que lo tenga):

- No es un proyecto para producción real: no va a tener usuarios reales ni necesita escalar a miles de personas ni tener altísima seguridad.
- No reemplaza tu proyecto `springboot-web` (carpeta 01), que es algo tuyo aparte, sin relación con esto.
- No busca ser "bonito" ni tener un diseño elaborado — el foco es que el código refleje bien cada tema del curso, no que se vea como un producto terminado.

## Descripción del proyecto: ¿qué es LigaPro?

LigaPro es un sistema de gestión de torneos de fútbol amateur (piensa en una liga local con varios equipos, jugadores, partidos y un calendario de torneo). No es una liga real ni algo que vayas a lanzar — es el "caso de estudio" sobre el que vas a practicar cada tema del curso, elegido porque se ve bien en un portafolio: tiene relaciones de datos ricas, roles de usuario claros, y reportes reales que exportar.

El sistema gira alrededor de cuatro ideas centrales, que en el mundo real cualquier liga deportiva necesita:

**Los equipos.** Quiénes compiten: su nombre, ciudad, año de fundación y estadio. Es lo primero que vas a construir, y es la base sobre la que se apoya casi todo lo demás.

**Los jugadores.** Las personas que juegan en cada equipo: su posición, su dorsal, y más adelante su ficha completa (perfil, foto, contacto de emergencia).

**Los partidos.** El corazón del sistema: qué equipos se enfrentan, en qué torneo, quién arbitra, y qué pasó minuto a minuto (goles, tarjetas). Esta es la parte que más conecta entre sí los distintos temas del curso, porque un partido necesita equipos, jugadores, cálculos de marcador, y (más adelante) quedar guardado en una base de datos real.

**Los usuarios con permisos.** Ya avanzado el curso, el sistema necesita que no cualquiera pueda registrar resultados o crear equipos — solo un administrador o un árbitro autorizado. Ahí es donde entra la seguridad: quién puede entrar, con qué contraseña, y qué le está permitido hacer.

A partir de esas cuatro piezas, el proyecto va creciendo con el curso: primero todo vive en memoria (sin base de datos), después pasa a MySQL con relaciones completas entre equipos, jugadores, torneos y partidos, después se le agrega manejo de errores y medición de tiempos, después seguridad con roles, después se despliega en la nube, y finalmente se le construyen dos interfaces visuales (React y Angular) para usarlo desde un navegador en vez de solo por código. Los bonus tracks, al final, vuelven sobre este mismo sistema para reforzar temas puntuales (formularios, traducciones, exportar tablas de posiciones) que no alcanzaron a cubrirse en el cuerpo principal del curso.

La idea es simple: no estás haciendo 30 ejercicios sueltos. Estás construyendo una plataforma de gestión deportiva, un pedazo a la vez, y cada sección del curso es la herramienta que te permite construir el siguiente pedazo.
