# Notas — Sección 2: Inyección de Dependencias (IoC)

## Resumen

## Conceptos clave

### Interfaces

Ya sabemos lo que son las interfaces pero hay un truco en los nombres de los archivos para nombrarlos cuando es una interfaz o una implementacion.

Cuando es interfaz: IProduct.java
Cuando es implementacion: ProductImpl.java

### Beans

Son basicamente los componentes manejados por spring internamente, esta el ```@Bean```, es el mas generico de todos el mas primitivo, luego el ```@Component```, de el derivan el resto como por ejemplo: ```@Repository```, ```@Service```, ```@Controller```.

Para utilizar el componente ```@Bean``` usamos la anotacion ```@Configuration``` la cual le indica a spring que esto sera un componente que el puede manejar.



Nota: Otro truco semantico pa inyectar archivos si estas usando interfaces es por interfaz, no poir implementacion debido a qe si el dia de mañana se cambia algo de la interfaz puede que de error al implementar su impl.

### Inyeccion de dependencias

Pasar a un objecto B la instancia/referencia de un objeto A atravez de un atributo 

Hay varias formas de llevar a cabo la inyeccion de dependencias

- **Por atributo:**

```
@Autowired
private PedidoRepository repo;
```

Es de las mas comunes pero de las menos recomendadas por lo dificil de testear que es y por que esconde que necesita realmente tu clase

- **Por Setter:**

```
@Autowired
public void setRepo(PedidoRepository repo) {
    this.repo = repo;
}
```

Esta es bastante comun cuando la dependencia no es obligatoria y vpuede ser inyectada en el transcurso de la ejecucion


- **Por Constructor (La mas recomendada):**

```
@Service
public class PedidoService {
    private final PedidoRepository repo;
    private final NotificacionService notificacionService;

    public PedidoService(PedidoRepository repo, NotificacionService notificacionService) {
        this.repo = repo;
        this.notificacionService = notificacionService;
    }
}
```

Esta es la forma que mas se recomienda usar en la mayoria de los casos, es mas estricta, mas segura y evita erroes futuros o errores de compilacion, tambien son faciles de testear.

### @Primary @Qualifier

Cuando nosotros hacemos la inyeccion de dependencias atravez de una interfaz spring siempre busca la implementacion de esa interfaz para proveerla, pero hay ocaciones las que tenemos mas de una implementacion, por lo que estas 2 notaciones nos solucionarian ese problema.

- **@Primary** -> Marca una implementacion de la interfaz que estamso intentando inyectar como la principal por lo que spring iria directo a esa

- **@Qualifier** -> Con esto lo que podemos hacer es inyectar a una implementacion en especifico, aqui un ejemplo de como usarlo:

```
 public ProductServiceImpl(@Qualifier("productRepositoryImpl") IProductRepository repository) {
        this.repository = repository;
    }
```

Se referencia el nombre de la clase de la implementacion con la primera letra en minuscula siempre, o hay un pequeño truco, en las anotaciones puedes colocar el nombre que le quieres dar a ese repo, servicio o lo que sea, asi:

```
@Service("ProductService")
public class ProductServiceImpl {}
```

de esta forma vas al Qualifier y pones ese mismo nombre y ya, sin necesidad de minuscula  

### Scope en Spring boot

El scope en spring boot se podria definir como el lugar en donde viven los objetos. Puedes definir varios tipos de scope:

- **@RequestScope** -> Define que un objeto solo viva a lo largo de una peticion y que luego se destruya, es decir: el usuario hace un get a un endpoint el objeto solo vivira lo que se demore ese endpoint dando respuesta, luego se destruye y para otra peticion se crea de nuevo

- **@SessionScope** -> Define quen un objeto solo viva durante una sesion HTTP, la cual podemos definir que es por ejemplo cuando vos haces una consulta a la api desde postman, aunque la api haya devuelto la respuesta, eso automaticamente es una sesion y ese objeto vivira ahi hasta que cierres postman o si lo hiciste en la web hasta que la pestaña se cierre.

- **Singleton** -> Es el mas amplio este vive desde que se ejecuta la aplicacion hasta que se detiene ese es el cilo de vida de todos los objetos

### Leer archivo json

```
    Resource resource = new ClassPathResource("product.json");
    ObjectMapper mapper = new ObjectMapper();
    try {
            list = Arrays.asList(mapper.readValue(resource.getFile(), Product[].class));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
```

Otra forma de inyectar el archivo seria asi

```
    @Value("classpath:product.json")
    private Resource resource;

    ObjectMapper mapper = new ObjectMapper();
    try {
            list = Arrays.asList(mapper.readValue(resource.getFile(), Product[].class));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
```

El ObjectMapper convierte cualquier string o archivo a un elemento de java.

### Crear bean con @Bean

```
package com.yaider.springboot.di.app.springboot_di.config;

import com.yaider.springboot.di.app.springboot_di.repositories.IProductRepository;
import com.yaider.springboot.di.app.springboot_di.repositories.ProductRepositoryJson;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;


@Configuration
public class ConfigEnv {
    @Bean
    @Primary
    public IProductRepository productRepositoryJson(){
        return new ProductRepositoryJson();
    }
}

```

Esto lo hacemos cuando queremos hacer algo mas elaborado, con mas configuraciones y eso o con mas proceso de por medio, pero esto tranquilamente lo reemplazamos con un ```@Repository``` y listo.

Si queremos implementarlo con Qualifier lo que llamamos es el nombre del metodo, en este caso: productRepositoryJson.



## Dudas / Cosas que investigar

## Enlaces útiles
