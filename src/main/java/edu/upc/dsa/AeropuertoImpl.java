package edu.upc.dsa;

import edu.upc.dsa.exceptions.AvionNotFoundException;
import edu.upc.dsa.exceptions.VueloNotFoundException;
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

    public void añadirVuelo(Vuelo vuelo) throws AvionNotFoundException {
        for(Avion a : aviones){
            if (a.getAvionId().equals(vuelo.getAvion())){
                for (Vuelo v : vuelos){
                    if (v.getvueloId().equals(vuelo.getvueloId())) {
                        // El vuelo ya existe, lo actualizamos
                        v.setAvion(vuelo.getAvion());
                        v.setHllegada(vuelo.getHllegada());
                        v.setHsalida(vuelo.getHsalida());
                        v.setOrigen(vuelo.getOrigen());
                        v.setDestino(vuelo.getDestino());
                        v.setMaletas(vuelo.getMaletas());
                        logger.info("Vuelo " + vuelo.getvueloId() + " actualizado.");
                        return;
                    }
                }
                vuelos.add(vuelo);
                logger.info("Vuelo " + vuelo.getvueloId() + " añadido.");
                return;
            }
        }
        logger.error("El avión con ID " + vuelo.getAvion() + " no existe.");
        throw new AvionNotFoundException("El avión con ID " + vuelo.getAvion() + " no existe.");
    }

    public void facturarMaleta(Maleta maleta, String vueloId) throws VueloNotFoundException {
        for (Vuelo v : vuelos){
            if(v.getvueloId().equals(vueloId)){
                maleta.setId(generarIdMaleta());
                v.getMaletas().push(maleta);
                logger.info("Maleta " + maleta.getId() + " facturada para el vuelo " + vueloId);
                return;
            }
        }
        logger.error("El vuelo con ID " + vueloId + " no existe.");
        throw new VueloNotFoundException("El vuelo con ID " + vueloId + " no existe.");
    }

    public List<Maleta> maletasFacturadas(Vuelo vuelo) throws VueloNotFoundException {
        List<Maleta> Maletas;
        for (Vuelo v : vuelos) {
            if (v.getvueloId().equals(vuelo.getvueloId())) {
                Maletas = new ArrayList<>(v.getMaletas());
                return Maletas;
            }
        }
        logger.error("El vuelo con ID " + vuelo.getvueloId() + " no existe.");
        throw new VueloNotFoundException("El vuelo con ID " + vuelo.getvueloId() + " no existe.");
    }
    public int getNumAviones(){
        return aviones.size();
    }
    public int getNumVuelos(){
        return vuelos.size();
    }
}
