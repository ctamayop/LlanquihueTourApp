package cl.llanquihuetour.model;

/**
 * Representa a un proveedor que presta servicios a la agencia
 * Hereda los datos generales de Persona e implementa
 * las acciones definidas en la interfaz Registrable
 */
public class Proveedor extends Persona implements Registrable {

    private String empresa;
    private String tipoServicio;

    /**
     * Crea un proveedor con sus datos personales
     * y la información del servicio que entrega
     *
     * @param rut RUT del proveedor
     * @param nombre nombre de la persona de contacto
     * @param telefono número de contacto
     * @param correo correo electrónico
     * @param direccion dirección del proveedor
     * @param empresa nombre de la empresa
     * @param tipoServicio servicio prestado a la agencia
     */
    public Proveedor(Rut rut, String nombre, String telefono,
                     String correo, Direccion direccion,
                     String empresa, String tipoServicio) {

        // Envía los datos comunes al constructor de Persona.
        super(rut, nombre, telefono, correo, direccion);
        this.empresa = empresa;
        this.tipoServicio = tipoServicio;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    /**
     * Informa que el proveedor fue registrado correctamente
     */
    @Override
    public void registrar() {
        System.out.println("Proveedor registrado correctamente.");
    }

    /**
     * Muestra los datos completos del proveedor
     */
    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

    /**
     * Devuelve los datos heredados de Persona junto con
     * la empresa y el tipo de servicio del proveedor
     */
    @Override
    public String toString() {
        return "=== PROVEEDOR ==="
                + "\n" + super.toString()
                + "\nEmpresa: " + empresa
                + "\nTipo de servicio: " + tipoServicio;
    }
}