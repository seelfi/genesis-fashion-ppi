# Genesis Fashion 👕

Módulo de gestión de inventario para Genesis S.A.S., una tienda de ropa urbana
ubicada en Bello, Antioquia. Proyecto desarrollado como parte del laboratorio
de Ajax en JSF 2 - Java EE, Tecnológico de Antioquia 2026.

## ¿Qué hace este módulo?

Permite al administrador gestionar el inventario de productos del catálogo:
- Registrar nuevos productos (nombre, categoría, talla, color, precio, stock)
- Listar todos los productos disponibles
- Editar información de un producto existente
- Eliminar productos del inventario
- Buscar productos por nombre en tiempo real sin recargar la página (Ajax)

## Relación con el laboratorio

Este módulo aplica los mismos conceptos del laboratorio de Java EE
pero con herramientas modernas:

| Laboratorio (NetBeans 8.2 + GlassFish) | Este proyecto (IntelliJ + Spring Boot) |
|---|---|
| EJB Stateless + AbstractFacade | @Service + JpaRepository |
| ManagedBean + faces-config.xml | @Controller |
| JSF + <f:ajax> | Thymeleaf + fetch() API |
| persistence.xml + glassfish-resources.xml | application.properties |
| Java DB (Derby) | H2 en memoria |

## Tecnologías utilizadas

- Java 21
- Spring Boot 3
- Spring Data JPA
- Thymeleaf
- H2 Database
- Lombok
- IntelliJ IDEA

## Cómo correr el proyecto

### Requisitos
- JDK 21 o superior
- IntelliJ IDEA

### Pasos
1. Clonar el repositorio
   git clone https://github.com/seelfi/genesis-fashion.git

2. Abrir en IntelliJ IDEA
   File → Open → seleccionar la carpeta del proyecto

3. Esperar que Maven descargue las dependencias automáticamente

4. Correr la aplicación
   Clic en el botón Run sobre GenesisFashionApplication.java

5. Abrir en el navegador
   http://localhost:8080/productos

### Ver la base de datos
http://localhost:8080/h2-console
URL: jdbc:h2:mem:genesisdb

## Estructura del proyecto

src/main/java/com/genesis/fashion/
├── model/
│   └── Producto.java          → Entidad JPA (equivalente a Customer.java del lab)
├── repository/
│   └── ProductoRepository.java → Acceso a datos (equivalente a AbstractFacade del lab)
├── service/
│   └── ProductoService.java   → Lógica de negocio (equivalente a CustomerFacade del lab)
└── controller/
└── ProductoController.java → Controlador (equivalente al ManagedBean del lab)

src/main/resources/
├── templates/productos/
│   ├── listar.html            → Vista listado con búsqueda Ajax
│   └── formulario.html        → Vista formulario crear/editar
└── application.properties     → Configuración BD (equivalente a persistence.xml del lab)

## Autor

- Juan Pablo Alvarez Monsalve


Tecnológico de Antioquia — Técnico Profesional en Sistemas 2026