package cl.llanquihuetour.model;

import java.util.ArrayList;

/**
 * Representa una orden de compra realizada por un cliente
 * Mantiene una colección de productos y permite calcular
 * el valor total de la orden
 */
public class OrdenDeCompra {

    private int numeroOrden;
    private Cliente cliente;
    private ArrayList<Producto> productos;

    /**
     * Crea una orden asociada a un cliente e inicializa
     * una colección vacía de productos
     *
     * @param numeroOrden número identificador de la orden
     * @param cliente cliente que realiza la compra
     */
    public OrdenDeCompra(int numeroOrden, Cliente cliente) {
        this.numeroOrden = numeroOrden;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    public int getNumeroOrden() {
        return numeroOrden;
    }

    public void setNumeroOrden(int numeroOrden) {
        this.numeroOrden = numeroOrden;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    /**
     * Agrega un producto a la colección de la orden
     *
     * @param producto producto que será incorporado
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    /**
     * Recorre los productos de la orden y suma sus precios
     *
     * @return valor total de la orden
     */
    public int calcularTotal() {
        int total = 0;

        for (Producto producto : productos) {
            total += producto.getPrecio();
        }

        return total;
    }

    /**
     * Devuelve un resumen de la orden de compra
     */
    @Override
    public String toString() {
        return "=== ORDEN DE COMPRA ==="
                + "\nNúmero de orden: " + numeroOrden
                + "\nCliente: " + cliente.getNombre()
                + "\nCantidad de productos: " + productos.size()
                + "\nTotal: $" + calcularTotal();
    }
}