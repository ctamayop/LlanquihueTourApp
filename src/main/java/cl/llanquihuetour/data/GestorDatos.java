package cl.llanquihuetour.data;

import cl.llanquihuetour.model.OrdenDeCompra;
import cl.llanquihuetour.model.Producto;
import cl.llanquihuetour.model.Registrable;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona las colecciones principales del sistema
 * Almacena personas registrables, productos y órdenes de compra
 */
public class GestorDatos {

    /*
     * Lista polimórfica que permite almacenar distintos objetos
     * que implementen la interfaz Registrable.
     */
    private List<Registrable> personas;

    private List<Producto> productos;
    private List<OrdenDeCompra> ordenes;

    /**
     * Inicializa las colecciones vacías al crear el gestor
     */
    public GestorDatos() {
        this.personas = new ArrayList<>();
        this.productos = new ArrayList<>();
        this.ordenes = new ArrayList<>();
    }

    public List<Registrable> getPersonas() {
        return personas;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public List<OrdenDeCompra> getOrdenes() {
        return ordenes;
    }

    /**
     * Agrega una persona registrable a la colección
     *
     * @param persona cliente, empleado o proveedor que será almacenado
     */
    public void agregarPersona(Registrable persona) {
        personas.add(persona);
    }

    /**
     * Agrega un producto a la colección
     *
     * @param producto producto o servicio turístico que será almacenado
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    /**
     * Agrega una orden de compra a la colección
     *
     * @param orden orden que será almacenada
     */
    public void agregarOrden(OrdenDeCompra orden) {
        ordenes.add(orden);
    }

    /**
     * Recorre la lista polimórfica y muestra los datos
     * de cada persona registrada.
     */
    public void mostrarPersonas() {
        for (Registrable persona : personas) {
            persona.mostrarDatos();
            System.out.println();
        }
    }

    /**
     * Recorre y muestra todos los productos registrados
     */
    public void mostrarProductos() {
        for (Producto producto : productos) {
            System.out.println(producto);
            System.out.println();
        }
    }

    /**
     * Recorre y muestra todas las órdenes de compra registradas
     */
    public void mostrarOrdenes() {
        for (OrdenDeCompra orden : ordenes) {
            System.out.println(orden);
            System.out.println();
        }
    }
}
