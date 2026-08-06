# Ferretería · Sistema de Gestión

Aplicación web para la gestión del inventario de una ferretería: alta, edición, listado y eliminación de **productos**, **marcas** y **categorías**.

Desarrollada como prueba técnica, utilizando **Spring Boot** en el backend y **Thymeleaf** para el renderizado de vistas del lado del servidor.

## 🛠️ Tecnologías utilizadas

- **Java** (Spring Boot)
- **Spring MVC** — controllers para las vistas web
- **Spring Data JPA** — persistencia
- **Thymeleaf** — motor de plantillas del lado del servidor, con fragments reutilizables
- **Base de datos:** _MySQL _
- **HTML5 y CSS3 puro** — sin frameworks de CSS (Bootstrap, Material, etc.),responsive
- **Maven** — gestión de dependencias y build

## ✨ Funcionalidades

- CRUD completo de **Productos** (nombre, marca, categoría, precio, stock, descripción)
- CRUD completo de **Marcas**
- CRUD completo de **Categorías**
- Validación de campos obligatorios, tanto del lado del cliente (HTML5 + JS) como del servidor
- Navegación entre secciones con indicador de sección activa
- Diseño responsive: la tabla de productos se adapta a formato de tarjetas en pantallas móviles
- Borrado lógico _(completar si aplica: los registros no se eliminan físicamente, se marcan como `deleted`)_

## 📂 Estructura del proyecto

```
src/main/java/.../
├── controller/       # Controllers web (ProductWebController, BrandWebController, CategoryWebController)
├── model/            # Entidades: Product, Brand, Category
├── repository/       # Repositorios JPA
└── service/          # Lógica de negocio y validaciones

src/main/resources/
├── static/css/       # styles.css (hoja de estilos única, sin frameworks)
├── templates/
│   ├── fragments/    # topbar.html (header + nav reutilizable)
│   ├── Products/     # list.html, form.html
│   ├── Brands/       # list.html, form.html
│   └── Categories/   # list.html, form.html
└── application.properties
```

## 🚀 Cómo ejecutar el proyecto

### Requisitos previos
- Java 21
- Maven 3.8+

### Pasos

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/aguirremarcela/PruebaTecnica.git
   cd PruebaTecnica
   ```

2. Compilar y ejecutar:
   ```bash
   ./mvnw spring-boot:run
   ```
   (en Windows: `mvnw.cmd spring-boot:run`)

3. Abrir en el navegador:
   ```
   http://localhost:8080/products
   ```

## 🖼️ Capturas

![Listado de productos](docs/listProducts.png)

## 👤 Autor

Marcela Aguirre
