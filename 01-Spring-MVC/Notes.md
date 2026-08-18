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
identifica un metodo como una entrada tipo get, estos tienen una caracteristica muy util y es definir varias rutas para un mismo metodo asi:

```
@GetMapping({"","/","/home"})
    public String home(){
        
    }
```

Ahi estamos definiendo que cuando se ingrese a cualquier de esas 3 rutas va a ingresar al metodo 

### Redirect y Forward
Los 2 casi que hacen lo mismo, te redireccionan a otra ruta existente en el proyecto la gran diferencia es que redirect te pone ahi fisicamente en la ruta a la que esta redireccionando y reinicia todos tus parametros y eso, pero el forward solo te muestra la pagina pero la ruta no sera la de la pagina a la que fuiste redirigido si no en la de la pagina encargada de redirigirte

Ejemplo de forward:

```
@GetMapping({"","/","/home"})
    public String home(){
        return "forward:/details";
    }
```

Ejemplo de redirect:

```
@GetMapping({"","/","/home"})
    public String home(){
        return "redirect:/details";
    }
```

### Empaquetar aplicacion
Empaquetar en spring es basicamente lo mismo que hacer el build en nest/node con ```npm run build```, aqui se hace de la siguiente manera:

para empaquetar:


```
.\mvnw clean package 
```

Esto devuelve un unico archivo .jar el cual ejecutas de la siguente manera:

```
java -jar target/archivo.jar
```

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

### HttpServletRequest
Es el objeto que representa la peticion HTTP que llega del cliente al servidor, si lo relacionamos con algo conocido podriamos decir que el HttpServletRequest es el equivalente al req en node ya que ahi se guarda toda la informacion de la peticion, como el tipo de metodo rest por el que se envio, la ruta por la que se envio, los parametros, etcetera. Este es uno de sus usos:

```
@GetMapping("/request")
    public ParamMixDto request(HttpServletRequest request){
        ParamMixDto params = new ParamMixDto();
        params.setMessage(request.getParameter("text"));
        params.setCode(Integer.parseInt(request.getParameter("code")));
        return params;
    }
```

### @PathVariable
Es una anotacion que usamos para definir pathvariable, esto como para relacionarlo o para definirlo es cuando nosotros llamamos a la ruta y le colocamos un valor personalizado, asi: ```/api/{valor}```. Asi se usa:

```
    @GetMapping("/baz/{message}")
    public ParamDto baz(@PathVariable String message){
        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
    }
```
Este tambien es un poco parecido a requestParam ya que tambien podemos modificar ciertas cosas como el nombre del pathvariable

Esta notacion es el estandar para las pathvariable, es el que mas se usa.

### Usar variables de entorno
Para usar las variables de entorno primero debemos saber que las debemos definir en el archivo aplication.properties o crear uno diferente, luego desde la clase que la vayamos a usar usamos la notacion @value en un param asi:

```
@value("${nombre_variable}")
private String var;
```

Un dato importante es que si vos en los env se parsean solas con el tipo de variable que este conteniendo su valor en la clase, por lo que si es erroneo va a fallar.

Otra forma de acceder alas env es usando la clase Environment de la siguiente manera:

```
@Autowired
private Environment env;


env.getProperty("config.message")

```

### Establecer otros archivos properties
Lo primero y por orden de las carpetas y archivos, es crear el archivo en resources al nivel del application.properties, una vez creado ahi debes crear un archivo de configuracion y establecer ese archivo como properties de manera gloabal con esta notacion: ```@PropertySource("classpath:values.properties")```, de la siguiente manera:

```
package com.yaider.curso.springboot.webapp.springboot_web;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration

@PropertySource("classpath:values.properties")
public class ValuesConfig {
}

```

O simplemente pudes hacerlo en el springbootwebApplication

```
package com.yaider.curso.springboot.webapp.springboot_web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:values.properties")
public class SpringbootWebApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootWebApplication.class, args);
	}

}

```

O puedes definir varios archivos properties asi:

```
package com.yaider.curso.springboot.webapp.springboot_web;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration
@PropertySources({
        @PropertySource("classpath:values.properties")
})
public class ValuesConfig {
}

```

### SpEL
SpEL o Spring Expression Lnaguage es un mini lenguaje de expresiones que creo spring con el cual podemos escribir pequeñas porciones de codigo como string y spring se encargara de evaluarlas, OJO para que spring interprete esto se deben cumplir 2 condiciones:

1. Solo hay ciertas anotaciones o ciertos que cojen estas expresiones y las mandan al motor que las interpretan por lo que no en todo lado se pueden ejecutar
2. Las expresiones deben tener alguno de estos 2 formatos ```#{}``` que es ya para escribir expresiones puras alli osea ejecutar tu codigo ahi o ```${}``` que en spring es para ller variables del properties y en thymeleaf es pa acceder a datos del modelo de datos.

Algunos ejemplos:

```
@Value("#{2 + 2}")
private int resultado; // 4

@Value("${server.port}")
private int puerto;
```

### Hacer build de tu aplicacion
Para hacer el build tenemos que usar el archivo mvnw que esta en todos los proyectos de spring boot y ejecutando el siguiente comando:

```
./mvnw clean package
```

Ese clean es para limpiar la carpeta target, para tener todo fresco.

Para ejecutar el archivo comprimido vamos al target desde la consola y escribimos lo siguiente:

```
java -jar archivo.jar
```

Normalmente este archivo tiene snapshot en su nombre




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

#### href
Para usar esta directiva en html usamos esto:

```
<a th:href="@{/list}">hola</a>
```

para mandar variables:

```
 <a th:href="@{'/list?user=' + ${user.name}}">hola</a>
 o 
 <a th:href="@{/list(user=user.name)}">hola</a>
```

o si quieres colocar mcas de una variable

```
 <a th:href="@{'/list?user=' + ${user.name} + '&user2='+ ${user.name}}">hola</a>
 o 
 <a th:href="@{/list(user=user.name, user2=user.name)}">hola</a>
```


## Dudas

- **Que es sobrecarga de constructures?**: 