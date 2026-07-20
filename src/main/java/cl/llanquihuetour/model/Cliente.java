package cl.llanquihuetour.model;

/**
 * Representa a un cliente de la agencia
 * Hereda los datos generales de Persona e implementa
 * las acciones definidas en la interfaz Registrable
 */
public class Cliente extends Persona implements Registrable {

    private Tarjeta tarjeta;

    /**
     * Crea un cliente con sus datos personales y su tarjeta
     *
     * @param rut RUT del cliente
     * @param nombre nombre del cliente
     * @param telefono número de contacto
     * @param correo correo electrónico
     * @param direccion dirección del cliente
     * @param tarjeta tarjeta asociada al cliente
     */
    public Cliente(Rut rut, String nombre, String telefono,
                   String correo, Direccion direccion,
                   Tarjeta tarjeta) {

        // Envía los datos comunes al constructor de Persona.
        super(rut, nombre, telefono, correo, direccion);
        this.tarjeta = tarjeta;
    }

    public Tarjeta getTarjeta() {
        return tarjeta;
    }

    public void setTarjeta(Tarjeta tarjeta) {
        this.tarjeta = tarjeta;
    }

    /**
     * Informa que el cliente fue registrado correctamente
     */
    @Override
    public void registrar() {
        System.out.println("Cliente registrado correctamente.");
    }

    /**
     * Muestra los datos completos del cliente
     */
    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

    /**
     * Devuelve los datos heredados de Persona
     * junto con la tarjeta del cliente
     */
    @Override
    public String toString() {
        return "=== CLIENTE ==="
                + "\n" + super.toString()
                + "\nTarjeta: " + tarjeta;
    }
}