package edu.upc.dsa.models;

public class Avion {

    private String avionId;
    private String modelo;
    private String compañia;

    public Avion(String id, String modelo, String compañia) {
        this.avionId = id;
        this.modelo = modelo;
        this.compañia = compañia;
    }
    public Avion(){}

    public String getAvionId() {
        return avionId;
    }

    public void setAvionId(String avionId) {
        this.avionId = avionId;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCompañia() {
        return compañia;
    }

    public void setCompañia(String compañia) {
        this.compañia = compañia;
    }
}
