# WheFrom – Full-Stack Web Application

## About the Project / Sobre el proyecto

**[EN]**

This personal project represents the completion of my Bachelor's Degree in Computer Engineering in 2024, as it was developed as my Bachelor's Degree Final Project.

WheFrom is a social network conceived and developed entirely from scratch, taking inspiration from features and mechanisms found in existing platforms such as Instagram, BeReal and Twitter (X).

Its main goal is to facilitate product promotion and discovery by brands looking to increase the visibility of their products. Additionally, any user can use the platform to share images and tag products they would like to showcase to the rest of the community.

The application incorporates a reward system provided by brands themselves, encouraging users to promote their products. In exchange for publishing posts featuring specific products, brands can offer users free products as an incentive.

Over the years, I became interested in revisiting the project and started a complete backend refactoring process. Thanks to the knowledge and experience I have gained since then, both academically and professionally, I have been able to significantly improve the code quality and overall application architecture.

**[ES]**

Este proyecto personal representa la finalización de mi Grado en Ingeniería Informática en 2024, ya que se trata de mi Trabajo de Fin de Grado (TFG).

WheFrom es una red social ideada y desarrollada desde cero, tomando como inspiración funcionalidades y mecanismos de plataformas actuales como Instagram, BeReal y Twitter (X).

Su principal objetivo es facilitar la promoción y el descubrimiento de productos por parte de marcas interesadas en dar visibilidad a sus artículos. Además, cualquier usuario puede utilizar la plataforma para compartir imágenes y etiquetar en ellas productos que quiera mostrar al resto de la comunidad.

La aplicación incorpora un sistema de recompensas ofrecidas por las propias marcas, que permite fomentar la promoción de sus productos. A cambio de publicaciones en las que los usuarios muestran determinados artículos, las marcas pueden ofrecerles productos gratuitos como incentivo.

Con el paso de los años, surgió mi interés por retomar el proyecto e iniciar un proceso de refactorización completa del backend. Gracias a los conocimientos y la experiencia adquiridos desde entonces, tanto en el ámbito académico como en el profesional, he podido mejorar significativamente la calidad del código y la arquitectura de la aplicación.

---

## Technical Overview / Descripción técnica

**[EN]**

Beyond implementing the application's functionality, one of the main goals of this project has been to improve its internal software quality through a refactoring process of the existing codebase.

Throughout this process, several software engineering principles and best practices have been applied, including:

- **SOLID Principles:** application of object-oriented design principles to achieve more modular, flexible and maintainable code. Particular attention has been paid to the Single Responsibility Principle and Dependency Inversion Principle, promoting better separation between application components.
- **Clean Code:** improving code readability and understandability through cohesive methods, descriptive naming, elimination of code duplication and simplification of business logic.
- **Design Patterns:** use of patterns such as Factory, Simple Factory, Strategy, Repository and DTO, together with dependency injection mechanisms, to decouple components and improve data access organization and communication between application layers.
- **Separation of Concerns:** reorganizing responsibilities across entities, services, DAOs and DTOs, ensuring that each component has clearly defined responsibilities.
- **Testing:** reviewing and improving automated tests, with particular emphasis on validating business rules and the behavior of different use cases.

The main goal of these improvements has been to build a more robust, scalable and maintainable application, making future enhancements easier and reducing coupling between components.

**[ES]**

Además del desarrollo funcional de la aplicación, uno de los principales objetivos de este proyecto ha sido mejorar la calidad interna del software mediante un proceso de refactorización del código existente.

Durante este proceso se han aplicado principios y buenas prácticas de ingeniería del software, entre los que destacan:

- **Principios SOLID:** aplicación de principios de diseño orientado a objetos para conseguir un código más modular, flexible y fácil de mantener. Se ha prestado especial atención a la responsabilidad única y a la inversión de dependencias, favoreciendo una mejor separación entre los distintos componentes de la aplicación.
- **Clean Code:** mejora de la legibilidad y comprensión del código mediante métodos más cohesionados, nombres descriptivos, eliminación de duplicidades y simplificación de la lógica de negocio.
- **Patrones de diseño:** utilización de patrones como Repository y DTO, junto con mecanismos de inyección de dependencias, para desacoplar componentes y organizar mejor el acceso a datos y la comunicación entre las distintas capas de la aplicación.
- **Separación de responsabilidades:** reorganización de la lógica entre entidades, servicios, DAOs y DTOs, procurando que cada componente tenga responsabilidades bien definidas.
- **Testing:** revisión y mejora de las pruebas automatizadas, prestando especial atención a la validación de las reglas de negocio y al comportamiento de los distintos casos de uso.

El objetivo de estas mejoras ha sido conseguir una aplicación más robusta, escalable y mantenible, facilitando futuras ampliaciones y reduciendo el acoplamiento entre sus componentes.

---

## Technologies / Tecnologías

| Area | Technologies |
|---|---|
| Backend | Java, Spring Boot |
| Frontend | React, JavaScript |
| Database | MySQL |
| Build & Dependencies | Maven, npm |
| Testing | JUnit |
| Version Control | Git, GitHub |
| Deployment | Railway |

---

## Project Structure / Estructura del proyecto

**[EN]**

The repository is organized into two main modules:

- **backend/** – REST API and business logic, developed with Java and Spring Boot.
- **frontend/** – User interface developed with React.

**[ES]**

El repositorio está organizado en dos módulos principales:

- **backend/** – API REST y lógica de negocio, desarrolladas con Java y Spring Boot.
- **frontend/** – Interfaz de usuario desarrollada con React.

---

## Author / Autor

- **Mauro Morán Marcos**
- mauro.moranm@gmail.com

---

## Database Setup / Configuración de la base de datos

**[EN]**

To configure the local MySQL database, follow these steps:

**[ES]**

Para configurar la base de datos MySQL localmente, sigue estos pasos:

```bash
# Start the MySQL server if it is not running
# (e.g. mysqld)

mysqladmin -u root create whefrom -p
mysqladmin -u root create whefromtest -p

mysql -u root -p

CREATE USER 'whefrom'@'localhost' IDENTIFIED BY 'whefrom';

GRANT ALL PRIVILEGES ON whefrom.*
TO 'whefrom'@'localhost' WITH GRANT OPTION;

GRANT ALL PRIVILEGES ON whefromtest.*
TO 'whefrom'@'localhost' WITH GRANT OPTION;

EXIT;
```

Two databases are created:

- `whefrom`: main application database.
- `whefromtest`: database used for automated tests.

---

## Running the Application / Ejecución de la aplicación

**[EN]**

Once the databases are configured, follow these steps to run the application.

**[ES]**

Una vez configuradas las bases de datos, sigue estos pasos para ejecutar el proyecto.

### Backend

```bash
cd backend

# Create database tables (first execution only)
mvn sql:execute

# Start the backend application
mvn spring-boot:run
```

### Frontend

```bash
cd frontend

# Install dependencies (first execution only)
npm install

# Start the frontend application
npm start
```

---

## License / Licencia

This project was developed for academic and personal purposes.
