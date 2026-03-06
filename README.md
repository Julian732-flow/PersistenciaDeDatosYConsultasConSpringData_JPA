# PersistenciaDeDatosYConsultasConSpringData_JPA
Proyecto Screenmatch con Spring Boot, JPA y PostgreSQL. Persistencia de datos, mapeo de relaciones y consultas con repositorios y JPQL.

📚 **Lo que aprendimos en la primera aula**
Buscar varias series en la API con un bucle que se detiene solo al salir del menú.

Uso de métodos privados para mejorar el encapsulamiento.

Mapeo de atributos de la API a atributos propios.

Conversión de datos de la API a una clase personalizada Serie.

Uso de OptionalDouble para manejar valores decimales y evitar excepciones.

Creación de un Enum para categorizar las series por género.

Consumo de la API de ChatGPT para traducir datos, agregando dependencias y configurando la clase de consumo.

📚 **Lo que aprendimos en la segunda aula**
Configurar tu entorno de Postgres: Instalamos la base de datos relacional y creamos la base de datos de series.

Preparar la aplicación para trabajar con bases de datos: Agregamos la dependencia de JPA al pom.xml y configuramos la conexión en application.properties.

Utilizar anotaciones de Hibernate para mapear entidades: Usamos @Entity, @Transient y @Column en la clase Serie para definir cómo se refleja en la tabla.

Manipular interfaces del tipo Repository: Creamos SerieRepository para realizar operaciones CRUD básicas.

Inyectar dependencias: Aprendimos que los repositorios deben declararse en clases gestionadas por Spring, usando @Autowired.

Trabajar con variables de entorno: Protegimos datos sensibles de la conexión con la base y la API usando variables de entorno.
