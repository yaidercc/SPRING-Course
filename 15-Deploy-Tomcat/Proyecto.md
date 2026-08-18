# Proyecto — Sección 16: Deploy en Apache Tomcat 10 Externo

## Contexto

Alternativa de deploy al AWS: empaqueta tu `ligapro` como WAR para Tomcat 10 externo.

## Pasos concretos

1. Cambia `packaging` a `war` en el `pom.xml`.
2. Haz que la clase principal extienda `SpringBootServletInitializer`.
3. Genera el WAR con `mvn clean package`.
4. Despliégalo en `webapps` de un Tomcat 10.
5. Verifica que el API responde en el puerto/contexto correcto.

## Reto adicional

Compara tiempos de arranque entre Tomcat embebido, Tomcat externo y AWS.

## Criterios de aceptación

- [ ] El WAR se despliega sin errores en Tomcat
- [ ] El API responde en el contexto esperado
