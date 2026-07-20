package cl.llanquihuetour.model;

/**
 * Representa a un empleado de la agencia
 * Hereda los datos generales de Persona e implementa
 * las acciones definidas en la interfaz Registrable
 */
public class Empleado extends Persona implements Registrable {

    private String cargo;
    private int sueldo;

    /**
     * Crea un empleado con sus datos personales y laborales
     *
     * @param rut RUT del empleado
     * @param nombre nombre del empleado
     * @param telefono número de contacto
     * @param correo correo electrónico
     * @param direccion dirección del empleado
     * @param cargo función que desempeña en la agencia
     * @param sueldo remuneración mensual del empleado
     */
    public Empleado(Rut rut, String nombre, String telefono,
                    String correo, Direccion direccion,
                    String cargo, int sueldo) {

        // Envía los datos comunes al constructor de Persona.
        super(rut, nombre, telefono, correo, direccion);
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public int getSueldo() {
        return sueldo;
    }

    public void setSueldo(int sueldo) {
        this.sueldo = sueldo;
    }

    /**
     * Informa que el empleado fue registrado correctamente
     */
    @Override
    public void registrar() {
        System.out.println("Empleado registrado correctamente.");
    }

    /**
     * Muestra los datos completos del empleado
     */
    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

    /**
     * Devuelve los datos heredados de Persona
     * junto con el cargo y sueldo del empleado
     */
    @Override
    public String toString() {
        return "=== EMPLEADO ==="
                + "\n" + super.toString()
                + "\nCargo: " + cargo
                + "\nSueldo: $" + sueldo;
    }
}