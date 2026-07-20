package cl.llanquihuetour.model;

/**
 * Representa un producto o servicio turístico
 * ofrecido por la agencia
 */
public class Producto {

    private String nombre;
    private String descripcion;
    private int precio;

    /**
     * Crea un producto con sus datos principales
     *
     * @param nombre nombre del producto o servicio
     * @param descripcion detalle del producto ofrecido
     * @param precio valor del producto en pesos chilenos
     */
    public Producto(String nombre, String descripcion, int precio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    /**
     * Calcula el subtotal de acuerdo con la cantidad solicitada
     *
     * @param cantidad número de unidades del producto
     * @return precio total correspondiente a la cantidad
     */
    public int calcularSubtotal(int cantidad) {
        return precio * cantidad;
    }

    /**
     * Devuelve los datos del producto en un formato legible
     */
    @Override
    public String toString() {
        return "Producto: " + nombre
                + "\nDescripción: " + descripcion
                + "\nPrecio: $" + precio;
    }
}