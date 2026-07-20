package cl.llanquihuetour.model;

/**
 * Define las acciones comunes que deben implementar
 * las entidades que pueden registrarse en el sistema
 */
public interface Registrable {

    /**
     * Registra la entidad dentro del sistema
     */
    void registrar();

    /**
     * Muestra los datos de la entidad registrada
     */
    void mostrarDatos();
}