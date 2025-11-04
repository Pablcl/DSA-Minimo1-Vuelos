package edu.upc.dsa.models;

import java.util.*;

public class Vuelo {

    private String vueloId;
    private String avion;
    private String hllegada;
    private String hsalida;
    private String origen;
    private String destino;
    private Stack<Maleta> maletas;

    public Vuelo(String vueloId, String avion, String hllegada, String hsalida, String origen, String destino) {
        this.vueloId = vueloId;
        this.avion = avion;
        this.hllegada = hllegada;
        this.hsalida = hsalida;
        this.origen = origen;
        this.destino = destino;
        this.maletas = new Stack<>();
    }
    public Vuelo() {}


    public void setvueloId(String vueloId) {
        this.vueloId = vueloId;
    }

    public String getvueloId() {
        return vueloId;
    }

    public String getAvion() {
        return avion;
    }

    public void setAvion(String avion) {
        this.avion = avion;
    }

    public String getHllegada() {
        return hllegada;
    }

    public void setHllegada(String hllegada) {
        this.hllegada = hllegada;
    }

    public String getHsalida() {
        return hsalida;
    }

    public void setHsalida(String hsalida) {
        this.hsalida = hsalida;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Stack<Maleta> getMaletas() {
        return maletas;
    }

    public void setMaletas(Stack<Maleta> maletas) {
        this.maletas = maletas;
    }
}

