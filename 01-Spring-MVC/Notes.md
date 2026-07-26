# SPRING MVC

## Dependencias

- **Spring web**: Es una dependencia que nos permite crear aplicaciones web con spring boot como apis rest, apps basadas en mvc y ademas nos proporcione las herramientas para manejar peticiones http, controladores y rutas

- **Devtools**: En pocas palabras nos permite que el codigo se compile en caliente cuando hacemos un cambio sin la necesidad de reiniciar el proyecto

- **Thymelead**: En resumen es un motor de plantillas como handlebars

## Estructura de un proyecto

- **pom.xml**: Es el archivo que tiene las dependencias del proyecto

- **mvnw**: permite ejecutar comandos de maven pero sin tenerlos instalado, esto para linux y macos

- **mvnw.cmd**: lo mismo que el anterior pero para windows

- **src/**: Contiene el codigo fuente del proyecto

- **src/main/java**: Contiene el archivo main o iniciador de la aplicacion y pues la raiz del proyecto en si, aqui es donde se crean todos los controladores y servicios de la api

- **src/main/resources**: Contiene las carpetas static para archivos estaticos como txt, imagenes y eso y templates que es cuando se usa un motor de plantillas como Thymelead, tambien contiene el archivo application.properties que vendria siendo el .env de spring boot

- **mvn/**: Contiene toda la configuracion necesaria para que se puedan ejecutar el mvnw.cmd y el mvn sin que el usuario lo tenga instalado

## Conceptos

### Dto
DTO o Data transfer object es una clase pojo que tiene los datos que se desean recibir en una peticion de parte del cliente o los datos que le vamos a devolver al cliente.

### Notaciones
Son como los decoradores de typescript, con la diferencia de que esta no solo da funcionalidades adicionales si no que le dice a spring como debe tratar la parte del codigo decorada con esto evitamos configurar ciertas cosas manualmente siendo spring el que se encarga de eso.

### Ejemplos de notaciones:

#### @Controller
identifica una clase como un controlador, este en especifico es para renderizar vistas html

#### @RestController
identifica una clase como un controlador tipo rest, este en especifico es para cuando vamos a crear api rest

#### @RequestMapping
Uno de sus principales usos es definir un endpoint de primer nivel o general que precede a todos los endpoints en la clase

```
@RequestMapping("/api")

```

#### @GetMapping
identifica un metodo como una entrada tipo get 

### @ModelAttribute
Es una anotacion de spring boot con la cual podemos mandar datos desde un controlador (@Controller: ya sabemos que estos son para renderizar plantillas html, no son apis), a todas las plantillas disponibles en este controlador, es decir que si llamamos 3 plantillas desde un controlador esas 3 plantillas van a poder acceder a esos datos decorados, ejemplo:

```
 @ModelAttribute("users")
    public List<User> usersModel(){
        User user1 = new User("Yaider", "Cordoba", "yaidercc@gmail.com");
        User user2 = new User("Cristian", "Grisales");
        User user3 = new User("Sebastian", "Arenas");

        List<User> users = Arrays.asList(user1, user2, user3);

        return users;
    }
```

### @RequestParam
Es una anotacion de spring MVC con la cual definimos parametros para los endpoints, son los que mandamos asi: ```api/ruta?param=valor```, asi los definimos:

```
@GetMapping("/foo")
    public ParamDto foo(@RequestParam(required = false, defaultValue = "Hola que tal", name="mensaje") String message){
        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
    }

```

Tambien podemos definir si es requerido o no, valor por defecto, o podemos definir un nombre personalizado para el parametro con el name aunque si no se pone el nombre sera el que le coloquemos a la variable entre otras cosas.

---

### Thymeleaf

Es un template engine, parecido o del mismo tipo que handlebars pero para java esta nos permite crear html dinamico en el servidor combinando html con datos del backend

#### Model

Es un puente de datos entre el controlador y la template html.

Asi se mandan:

```
@GetMapping("/details")
public String details(Model model){
    model.addAttribute("title", "Titulo de la pagina");
    model.addAttribute("name", "Yaider");
    model.addAttribute("lastname","Cordoba");
    return "details";
}
```

Asi se reciben:

```
<!doctype html>
<html lang="en"  xmlns:th="http:///www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title th:text="${title}">Document</title>
</head>
<body>
    <h1 th:text="${title}"/>
    <ul>
        <li th:text="${name}"></li>
        <li th:text="${lastname}"></li>
    </ul>
</body>
</html>
```

#### Directiva if 
Es parecido a la directiva ng-if de angular
```
<li th:if="${user.email}" th:text="${user.email}"></li>
```

#### each
El each es un loop que usamos para recorrer estructuras de datos como arrays, arraylist etc.

```
    <table>
        <thead>
            <tr>
                <th>Nombre</th>
                <th>Apellido</th>
                <th>Email</th>
            </tr>
        </thead>

       <tbody>
            <tr th:each="user: ${users}">
                <td th:text="${user.name}"></td>
                <td th:text="${user.lastname}"></td>
                <td th:text="${user.email}" th:if="${user.email != null}"></td>
                <td th:if="${not (user.email!=null)}">N/A</td>
            </tr>
       </tbody>
    </table>

```



## Dudas

- **Que es sobrecarga de constructures?**: 