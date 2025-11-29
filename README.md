# 💾 Acceso a Datos (AD) - Gestión de Productos TechMarket

Este repositorio contiene la solución a la prueba práctica trimestral de la asignatura de Acceso a Datos (AD), donde se aplicaron diversas técnicas de persistencia y gestión de datos en Java.

## Tecnologías y Herramientas Utilizadas

* **Lenguaje:** Java
* **IDE:** IntelliJ IDEA
* **Persistencia:** Java I/O (Ficheros binarios y de texto), Serialización (`Serializable`).
* **Datos Estructurados:** XML (Manipulación con DOM), XSLT (Transformación a HTML).
* **Bases de Datos:** MySQL (con JDBC para la conexión).
* **Gestión de la Base de Datos:**
    * **Docker:** Utilizado para la contenerización y ejecución del servidor MySQL.
    * **DBeaver:** Cliente de base de datos utilizado para la administración, visualización y ejecución de comandos SQL.
* **Buenas Prácticas JDBC:** Uso de `PreparedStatement` y gestión explícita de **Transacciones** (`commit` / `rollback`).

## Descripción de la Actividad

El objetivo de la actividad fue desarrollar una aplicación para la empresa ficticia **«TechMarket»** que gestiona productos tecnológicos, aplicando un flujo de trabajo que combina ficheros, XML y bases de datos.

### 1. Modelado y Serialización de Productos
* Se creó la clase **`Producto`** (implementando `Serializable`) con atributos: `id`, `nombre`, `precio` y `categoría`.
* Una lista de productos fue **serializada** y guardada en un fichero binario llamado **`productos.dat`**.

### 2. XML (Generación y Transformación)
* Los productos se **deserializaron** desde `productos.dat`.
* Se utilizó la API **DOM** para generar un archivo XML estructurado llamado **`productos.xml`**.
* Se aplicó una hoja de estilos **XSLT** para transformar `productos.xml` en un documento HTML navegable.

### 3. Base de Datos (JDBC, DML y Transacciones)
* Se configuró una conexión JDBC a una base de datos **`TechMarketDB`** con la tabla **`productos`**.
* Los datos del XML se insertaron en la tabla usando **`PreparedStatement`**.
* **Operaciones DML:** Se actualizó el precio de todos los productos de categoría "periféricos" (incremento del 10%).
* **Transacciones:** Se realizó una operación de borrado de un producto dentro de una transacción, con implementación de **`rollback`** en caso de fallo.
