![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluación Final Transversal – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre:** Constanza Alejandra Tamayo Pozo
- **Carrera:** Analista Programador Computacional
- **Asignatura:** Desarrollo Orientado a Objetos I
- **Sección:** 002A
- **Sede:** Duoc UC Online

---

## 📘 Descripción general del sistema
LlanquihueTourApp es una aplicación desarrollada en Java para representar y gestionar algunas de las operaciones de una agencia de turismo.

El sistema permite registrar clientes, empleados y proveedores, cargar productos turísticos desde un archivo de texto, buscar productos por nombre y crear órdenes de compra.

La información puede consultarse mediante un menú interactivo ejecutado desde la consola.

El proyecto aplica conceptos de Programación Orientada a Objetos, como encapsulamiento, herencia, composición, interfaces, polimorfismo, colecciones y manejo de excepciones.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
└── main/
    ├── java/
    │   └── cl/
    │       └── llanquihuetour/
    │           ├── app/         # Inicio de la aplicación y menú en consola
    │           │   ├── Main.java
    │           │   └── MenuPrincipal.java
    │           │
    │           ├── model/       # Clases que representan las entidades del sistema
    │           │   ├── Persona.java
    │           │   ├── Cliente.java
    │           │   ├── Empleado.java
    │           │   ├── Proveedor.java
    │           │   ├── Direccion.java
    │           │   ├── Rut.java
    │           │   ├── Tarjeta.java
    │           │   ├── Producto.java
    │           │   ├── OrdenDeCompra.java
    │           │   └── Registrable.java
    │           │
    │           ├── data/        # Administración de las colecciones del sistema
    │           │   └── GestorDatos.java
    │           │
    │           ├── service/     # Registro, búsqueda y visualización de datos
    │           │   └── AgenciaService.java
    │           │
    │           └── utils/       # Lectura de archivos y manejo de excepciones
    │               ├── LectorArchivo.java
    │               └── RutInvalidoException.java
    │
    └── resources/
        └── productos.txt        # Archivo con los productos turísticos

```
---

## Resumen de las clases principales y sus funciones

### `Main`

Es el punto de inicio de la aplicación. Carga los productos desde el archivo de texto, crea los datos de prueba, registra las personas, genera una orden de compra e inicia el menú principal.

### `MenuPrincipal`

Administra el menú interactivo en consola. Permite mostrar personas, clientes, productos y órdenes de compra, además de buscar productos por nombre.

### `Persona`

Representa la información común de las personas registradas en el sistema. Es la clase base de `Cliente`, `Empleado` y `Proveedor`.

### `Cliente`

Representa a un cliente de la agencia. Hereda de `Persona` y contiene la información de su tarjeta.

### `Empleado`

Representa a un trabajador de la agencia. Hereda de `Persona` e incorpora información sobre su cargo y sueldo.

### `Proveedor`

Representa a una persona o empresa que presta servicios a la agencia. Hereda de `Persona` y almacena la empresa y el tipo de servicio.

### `Producto`

Representa un producto o servicio turístico. Contiene su nombre, descripción y precio.

### `OrdenDeCompra`

Representa una compra realizada por un cliente. Permite agregar productos y calcular el valor total de la orden.

### `GestorDatos`

Administra las colecciones de personas, productos y órdenes de compra almacenadas en el sistema.

### `AgenciaService`

Gestiona el registro, búsqueda y visualización de los datos de la agencia. Conecta el menú con el gestor de datos.

### `LectorArchivo`

Lee el archivo externo `productos.txt` y convierte sus datos en objetos de tipo `Producto`.

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/ctamayop/LlanquihueTourApp.git
```

2. Abre el proyecto en IntelliJ IDEA.

4. Ejecuta el archivo `Main.java` desde el paquete `app`.

5. Sigue las instrucciones en consola.

---


**Repositorio GitHub:** https://github.com/ctamayop/LlanquihueTourApp
**Fecha de entrega:** [19/07/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal EFT



