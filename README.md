# RutaPet — Sistema de Gestión de Traslado de Mascotas

Aplicación de escritorio desarrollada en **Java 21** con **JavaFX** y **MySQL** para administrar clientes, cotizar tarifas de traslado (terrestre y aéreo) y hacer seguimiento del estado de cada envío.

## Integrantes
* **Javiera G.** *(puedes completar tu apellido)*
* **Isidora Améstica**

## Tecnologías Utilizadas
* **Lenguaje:** Java 21
* **Interfaz Gráfica:** JavaFX
* **Base de Datos:** MySQL 8.4 (conexión mediante JDBC y `PreparedStatement`)
* **Gestión de Dependencias:** Maven (`pom.xml`)

## Arquitectura y Programación Orientada a Objetos
El proyecto está organizado en cuatro paquetes principales:
* `model`: Implementa encapsulamiento, abstracción, herencia y polimorfismo mediante la clase abstracta `Traslado` y sus subclases `TrasladoTerrestre` (recargo por kilómetros, peso > 20 kg y *Van climatizada*) y `TrasladoAereo` (recargo por horas de vuelo y tamaño de jaula), además de la entidad `Cliente`.
* `dao`: Clases `ClienteDAO` y `TrasladoDAO` encargadas de las operaciones CRUD en MySQL.
* `service`: Clase `RutaPetService` con validaciones de negocio (RUT, teléfono de 9 dígitos, rango de peso entre 1 y 60 kg y protección de integridad referencial al eliminar clientes).
* `ui`: Controlador JavaFX (`RutaPetController`) y clase de arranque (`Launcher`).

## Cómo ejecutar el proyecto
1. Ejecutar el script SQL (`rutapet_db`) en **MySQL Workbench** para crear las tablas `cliente` y `traslado` junto con sus restricciones `CHECK`.
2. Verificar las credenciales de conexión a MySQL en la clase de conexión dentro del paquete `dao`.
3. Abrir el proyecto en **IntelliJ IDEA** como proyecto Maven y ejecutar la clase **`Launcher`**.
