package cl.llanquihuetour.model;

import cl.llanquihuetour.utils.RutInvalidoException;

/**
 * Representa el RUT de una persona
 * Permite limpiar y validar su formato antes de almacenarlo
 */
public class Rut {

    private String numero;

    /**
     * Crea un RUT y valida el formato ingresado
     *
     * @param numero RUT que se desea almacenar
     * @throws RutInvalidoException si el RUT no cumple con el formato requerido
     */
    public Rut(String numero) throws RutInvalidoException {
        setNumero(numero);
    }

    public String getNumero() {
        return numero;
    }

    /**
     * Limpia y valida el RUT antes de asignarlo al atributo
     *
     * @param numero RUT ingresado
     * @throws RutInvalidoException si el valor es nulo o tiene un formato incorrecto
     */
    public void setNumero(String numero) throws RutInvalidoException {

        if (numero == null) {
            throw new RutInvalidoException(
                    "El RUT no puede estar vacío."
            );
        }

        // Elimina puntos y espacios, y convierte la letra K a mayúscula.
        String rutLimpio = numero
                .replace(".", "")
                .replace(" ", "")
                .toUpperCase();

        // Valida entre 7 y 8 números, un guion y un dígito o letra K.
        if (!rutLimpio.matches("[0-9]{7,8}-[0-9K]")) {
            throw new RutInvalidoException(
                    "Formato de RUT no válido: " + numero
            );
        }

        this.numero = rutLimpio;
    }

    @Override
    public String toString() {
        return numero;
    }
}