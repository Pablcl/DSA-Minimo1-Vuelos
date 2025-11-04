package edu.upc.dsa;

import edu.upc.dsa.models.Avion;
import edu.upc.dsa.models.Maleta;
import edu.upc.dsa.models.Vuelo;
import java.util.*;
import org.apache.log4j.Logger;


@SuppressWarnings("ALL")

public class AeropuertoImpl implements Aeropuerto {

    private static final Logger logger = Logger.getLogger(AeropuertoImpl.class);

    private static AeropuertoImpl instance;

    private List<Avion> aviones;
    private List<Vuelo> vuelos;

    private AeropuertoImpl() {
        this.aviones = new ArrayList<>();
        this.vuelos = new ArrayList<>();
    }

    public static AeropuertoImpl getInstance(){
        if(instance == null){
            instance = new AeropuertoImpl();
        }
        return instance;
    }

    private int contadorMaletas = 1;

    private String generarIdMaleta() {
        return "BAG-" + (contadorMaletas++);
    }

    public void añadirAvion(Avion avion){
        for (Avion a : aviones){
            if (a.getAvionId().equals(avion.getAvionId())){
                a.setModelo(avion.getModelo());
                a.setCompañia(avion.getCompañia());
                return;
            }
        }
        aviones.add(avion);
    }
    public void añadirVuelo(Vuelo vuelo){
        for(Avion a : aviones){
            if (a.getAvionId().equals(vuelo.getAvion())){
                for (Vuelo v : vuelos){
                    if (v.getvueloId().equals(vuelo.getvueloId())) {
                        v.setAvion(vuelo.getAvion());
                        v.setHllegada(vuelo.getHllegada());
                        v.setHsalida(vuelo.getHsalida());
                        v.setOrigen(vuelo.getOrigen());
                        v.setDestino(vuelo.getDestino());
                        v.setMaletas(vuelo.getMaletas());
                        return;
                    }
                }
                vuelos.add(vuelo);
                return;
            }
        }
        logger.error("El avion no existe");
    }

    public void facturarMaleta(Maleta maleta, String vueloId){
        for (Vuelo v : vuelos){
            if(v.getvueloId().equals(vueloId)){
                maleta.setId(generarIdMaleta());
                v.getMaletas().add(maleta);
                break;
            }
        }
        logger.error("El vuelo no existe");
    }

    public Stack<Maleta> maletasFacturadas(Vuelo vuelo) {
        for (Vuelo v : vuelos) {
            if (v.getvueloId().equals(vuelo.getvueloId())) {
                return vuelo.getMaletas();
            }
        }
        logger.error("El vuelo no existe");
        return null;
    }
}
