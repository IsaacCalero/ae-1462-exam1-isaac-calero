# Preguntas — Arquitectura en Capas (Examen AE-1462)

## 1. ¿Qué es un controlador y de qué se encarga?
Un controlador es la capa que se encarga de atender los requests HTTP... Es el punto de entrada de la aplicación para el mundo exterior (los clientes de la API). Se encarga de recibir las peticiones HTTP, mapear los datos de entrada, delegar la ejecución a la capa de servicio y retornar la respuesta HTTP correspondiente con su respectivo código de estado.

## 2. ¿Qué responsabilidad tiene la capa de servicio?
Es el núcleo de la aplicación donde reside toda la lógica de negocio. Se encarga de procesar los datos, aplicar reglas, realizar cálculos (como impuestos o formateos), coordinar los flujos de información y transformar los DTOs en entidades y viceversa.

## 3. ¿Qué hace el repositorio y de qué se encarga?
Es la capa encargada del acceso y la persistencia de datos. Actúa como un puente directo entre nuestra aplicación y la base de datos (abstrayendo las consultas SQL mediante JPA), permitiendo realizar operaciones CRUD (guardar, buscar, actualizar, eliminar).

## 4. ¿Qué es una entidad y a qué se mapea en la base de datos?
Una entidad es una clase de Kotlin/Java anotada con @Entity que representa la estructura de una tabla en la base de datos. Cada instancia u objeto de esta clase corresponde directamente a una fila o registro dentro de esa tabla.

## 5. ¿Para qué sirve un DTO y por qué no devolvemos la entidad directamente?
Un DTO (Data Transfer Object) sirve para moldear y controlar exactamente qué datos viajan desde y hacia el cliente de la API. No devolvemos la entidad directamente para proteger la estructura interna de la base de datos, evitar bucles de serialización y desacoplar la lógica de negocio del modelo de persistencia.

## 6. ¿Cuál es la diferencia entre un Request y un Response?
El Request es el DTO que envía el cliente hacia la API con los datos necesarios para realizar una acción (por ejemplo, crear un libro). El Response es el DTO que la API le devuelve al cliente con el resultado procesado de su operación, incluyendo campos calculados o el ID autogenerado.

## 7. ¿Por qué separamos la aplicación en capas? Menciona una ventaja.
Separamos la aplicación para cumplir con el principio de responsabilidad única. Una gran ventaja es la mantenibilidad y escalabilidad: si el día de mañana cambia la base de datos o las reglas de negocio, solo modificamos la capa afectada sin romper el resto del sistema.

## 8. ¿Qué anotación se usa para marcar un controlador REST? ¿Y un servicio?
Para marcar un controlador REST se utiliza la anotación @RestController. Para indicar que una clase pertenece a la capa de lógica de negocio se utiliza la anotación @Service.

## 9. ¿Qué hace @RequestBody en un endpoint?
Indica a Spring Boot que debe tomar el cuerpo de la petición HTTP (que usualmente viene en formato JSON) y deserializarlo o convertirlo automáticamente en un objeto de Kotlin (como un DTO de Request).

## 10. ¿Cuál es el flujo que sigue un request desde que llega hasta que se guarda en la base de datos?
El Request HTTP llega al Controller, el cual extrae el cuerpo usando @RequestBody. El Controller invoca al Service pasándole este DTO. El Service ejecuta la lógica de negocio, transforma el DTO en una Entidad y llama al Repository. Finalmente, el Repository interactúa con la base de datos para guardar la información.