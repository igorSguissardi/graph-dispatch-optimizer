/**
 * Representa um endereço com coordenadas geográficas, rua, cidade e zona associada.
 */
public class Address {

    private long latitude;
    private long longitude;
    private String street;
    private String city;
    private Zone zone;

    /**
     * Constrói um objeto Address com a latitude, longitude, rua, cidade e zona especificadas.
     *
     * @param latitude  a coordenada de latitude
     * @param longitude a coordenada de longitude
     * @param street    a rua do endereço
     * @param city      a cidade do endereço
     * @param zone      a zona associada ao endereço
     */
    public Address(long latitude, long longitude, String street, String city, Zone zone) {
        this.latitude = setLatitude(latitude);
        this.longitude = setLongitude(longitude);
        this.street = setStreet(street);
        this.city = setCity(city);
        this.zone = setZone(zone);
    }

    /**
     * Retorna a latitude do endereço.
     *
     * @return a latitude
     */
    public long getLatitude() {
        return latitude;
    }

    /**
     * Define a latitude do endereço.
     *
     * @param latitude a nova latitude
     */
    public void setLatitude(long latitude) {
        this.latitude = latitude;
    }

    /**
     * Retorna a longitude do endereço.
     *
     * @return a longitude
     */
    public long getLongitude() {
        return longitude;
    }

    /**
     * Define a longitude do endereço.
     *
     * @param longitude a nova longitude
     */
    public void setLongitude(long longitude) {
        this.longitude = longitude;
    }

    /**
     * Retorna a rua do endereço.
     *
     * @return a rua
     */
    public String getStreet() {
        return street;
    }

    /**
     * Define a rua do endereço.
     *
     * @param street a nova rua
     */
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * Retorna a cidade do endereço.
     *
     * @return a cidade
     */
    public String getCity() {
        return city;
    }

    /**
     * Define a cidade do endereço.
     *
     * @param city a nova cidade
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Retorna a zona associada ao endereço.
     *
     * @return a zona
     */
    public Zone getZone() {
        return zone;
    }

    /**
     * Define a zona associada ao endereço.
     *
     * @param zone a nova zona
     */
    public void setZone(Zone zone) {
        this.zone = zone;
    }
}
