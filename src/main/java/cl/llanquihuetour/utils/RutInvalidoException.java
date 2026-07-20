package cl.llanquihuetour.utils;

/**
 * Excepción personalizada utilizada cuando el RUT ingresado
 * no cumple con el formato válido definido por el sistema
 */
public class RutInvalidoException extends Exception {

    /**
     * Crea la excepción con un mensaje que explica el error
     *
     * @param mensaje descripción del problema encontrado
     */
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}


