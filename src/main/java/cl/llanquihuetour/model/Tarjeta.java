package cl.llanquihuetour.model;

/**
 * Representa una tarjeta asociada a un cliente
 * Almacena el número, tipo y fecha de vencimiento
 */
public class Tarjeta {

    private String numero;
    private String tipo;
    private String fechaVencimiento;

    /**
     * Crea una tarjeta con sus datos principales
     *
     * @param numero número de la tarjeta
     * @param tipo tipo de tarjeta, por ejemplo crédito o débito
     * @param fechaVencimiento fecha de vencimiento de la tarjeta
     */
    public Tarjeta(String numero, String tipo, String fechaVencimiento) {
        this.numero = numero;
        this.tipo = tipo;
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    /**
     * Devuelve los datos de la tarjeta en un formato legible
     */
    @Override
    public String toString() {
        return "Número: " + numero
                + ", tipo: " + tipo
                + ", vencimiento: " + fechaVencimiento;
    }
}