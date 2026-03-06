<<<<<<< HEAD
![Programação-Java_ Persistencia de datos y consultas con Spring Data JPA](https://github.com/genesysR-dev/2066-java-persitencia-de-datos-y-consultas-con-Spring-JPA/assets/91544872/e0e3a9f8-afc7-4e7b-be83-469351ef2d70)

# ScreenMatch

Proyecto desarrollado durante el segundo curso de la formación Avanzando con Java de Alura

## 🔨 Objetivos del proyecto

* Avanzar en el proyecto Screenmatch, iniciado en el primer curso de la formación, creando un menú con varias opciones;
* Modelar las abstracciones de la aplicación a través de clases, enums, atributos y métodos;
* Consumir la API del ChatGPT(Opcional;
* Utilizar Spring Data JPA para persistir datos en la base de datos;
* Conocer varios tipos de bases de datos y utilizar PostgreSQL;
* Trabajar con varios tipos de consultas a la base de datos;
* Profundizar en la interfaz JPA Repository.
=======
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
>>>>>>> 3321b61b2fdb95185f411782655290ae4f2d159a
