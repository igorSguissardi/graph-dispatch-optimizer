package com.inteli.web_api.api.model;
/**
 * Classe que representa a Zona (Zone).
 */
public class Zone {
    private String region;
    private int number;

    /**
     * Constrói um objeto Zone com a região e o número especificados.
     *
     * @param region a região da zona
     * @param number o número associado à zona
     */
    public Zone(String region, int number) {
        setRegion(region);
        setNumber(number);
    }

    /**
     * Retorna a região da zona.
     *
     * @return a região
     */
    public String getRegion() {
        return region;
    }

    /**
     * Define a região da zona.
     *
     * @param region a nova região
     */
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Retorna o número associado à zona.
     *
     * @return o número
     */
    public int getNumber() {
        return number;
    }

    /**
     * Define o número associado à zona.
     *
     * @param number o novo número
     */
    public void setNumber(int number) {
        this.number = number;
    }
}
