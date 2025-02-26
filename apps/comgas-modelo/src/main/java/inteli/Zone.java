/**
 * Classe que representa a Zona (Zone).
 */
class Zone {
    private String region;
    private int number;

    public Zone(String region, int number) {
        this.region = setRegion(region);
        this.number = setNumber(number);
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}