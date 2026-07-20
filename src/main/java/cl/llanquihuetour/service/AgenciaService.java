package cl.llanquihuetour.service;

import cl.llanquihuetour.data.GestorDatos;
import cl.llanquihuetour.model.Cliente;
import cl.llanquihuetour.model.OrdenDeCompra;
import cl.llanquihuetour.model.Producto;
import cl.llanquihuetour.model.Registrable;
import cl.llanquihuetour.utils.LectorArchivo;

/**
 * Gestiona el registro, búsqueda y visualización
 * de los datos de la agencia
 */
public class AgenciaService {

    private GestorDatos gestorDatos;

    /**
     * Crea el servicio e inicializa el gestor de datos
     */
    public AgenciaService() {
        this.gestorDatos = new GestorDatos();
    }

    /**
     * Registra una persona en la colección y ejecuta
     * el comportamiento definido por la interfaz Registrable
     *
     * @param persona cliente, empleado o proveedor que será registrado
     */
    public void registrarPersona(Registrable persona) {
        gestorDatos.agregarPersona(persona);
        persona.registrar();
    }

    /**
     * Registra un producto o servicio turístico
     *
     * @param producto producto que será almacenado
     */
    public void registrarProducto(Producto producto) {
        gestorDatos.agregarProducto(producto);
        System.out.println("Producto registrado correctamente.");
    }

    /**
     * Carga productos desde un archivo de texto y los agrega
     * a la colección administrada por GestorDatos
     *
     * @param ruta ubicación del archivo de productos
     */
    public void cargarProductosDesdeArchivo(String ruta) {

        for (Producto producto : LectorArchivo.cargarProductos(ruta)) {
            gestorDatos.agregarProducto(producto);
        }

        System.out.println(
                "Productos cargados correctamente desde el archivo."
        );
    }

    /**
     * Registra una orden de compra en el sistema
     *
     * @param orden orden que será almacenada
     */
    public void registrarOrden(OrdenDeCompra orden) {
        gestorDatos.agregarOrden(orden);
        System.out.println("Orden registrada correctamente.");
    }

    /**
     * Busca un producto recorriendo la colección y comparando
     * su nombre sin distinguir mayúsculas y minúsculas
     *
     * @param nombre nombre del producto buscado
     * @return producto encontrado o null si no existe
     */
    public Producto buscarProductoPorNombre(String nombre) {

        for (Producto producto : gestorDatos.getProductos()) {

            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }

        return null;
    }

    /**
     * Muestra todas las personas registradas
     */
    public void mostrarPersonas() {
        gestorDatos.mostrarPersonas();
    }

    /**
     * Muestra todos los productos registrados
     */
    public void mostrarProductos() {
        gestorDatos.mostrarProductos();
    }

    /**
     * Muestra todas las órdenes de compra registradas
     */
    public void mostrarOrdenes() {
        gestorDatos.mostrarOrdenes();
    }

    /**
     * Recorre la lista polimórfica y muestra únicamente
     * los objetos que pertenecen a la clase Cliente
     */
    public void mostrarClientes() {

        for (Registrable persona : gestorDatos.getPersonas()) {

            /*
             * Comprueba el tipo real del objeto antes
             * de convertirlo a Cliente.
             */
            if (persona instanceof Cliente) {
                Cliente cliente = (Cliente) persona;
                cliente.mostrarDatos();
                System.out.println();
            }
        }
    }

    /**
     * Permite acceder al gestor y a sus colecciones
     *
     * @return gestor de datos utilizado por el servicio
     */
    public GestorDatos getGestorDatos() {
        return gestorDatos;
    }
}