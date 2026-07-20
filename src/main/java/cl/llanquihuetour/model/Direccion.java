package cl.llanquihuetour.model;

/**
 * Representa la dirección asociada a una persona
 * Almacena la calle, número, comuna y región
 */
public class Direccion {

    private String calle;
    private int numero;
    private String comuna;
    private String region;

    /**
     * Crea una dirección con todos sus datos
     *
     * @param calle nombre de la calle
     * @param numero número de la propiedad
     * @param comuna comuna donde se encuentra
     * @param region región correspondiente
     */
    public Direccion(String calle, int numero, String comuna, String region) {
        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;
        this.region = region;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Devuelve la dirección completa en un formato legible
     */
    @Override
    public String toString() {
        return calle + " " + numero
                + ", " + comuna
                + ", " + region;
    }
}