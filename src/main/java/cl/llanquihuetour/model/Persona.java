package cl.llanquihuetour.model;

/**
 * Representa los datos comunes de las personas relacionadas
 * con la agencia, como clientes, empleados y proveedores
 *
 * Utiliza composición, ya que contiene objetos de tipo Rut
 * y Direccion
 */
public class Persona {

    private Rut rut;
    private String nombre;
    private String telefono;
    private String correo;
    private Direccion direccion;

    /**
     * Crea una persona con sus datos personales y de contacto
     *
     * @param rut RUT de la persona
     * @param nombre nombre de la persona
     * @param telefono número de contacto
     * @param correo correo electrónico
     * @param direccion dirección asociada a la persona
     */
    public Persona(Rut rut, String nombre, String telefono,
                   String correo, Direccion direccion) {
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    /**
     * Devuelve los datos generales de la persona
     * en un formato legible
     */
    @Override
    public String toString() {
        return "RUT: " + rut
                + "\nNombre: " + nombre
                + "\nTeléfono: " + telefono
                + "\nCorreo: " + correo
                + "\nDirección: " + direccion;
    }
}