package edu.upc.dsa;

import edu.upc.dsa.exceptions.AvionNotFoundException;
import edu.upc.dsa.exceptions.VueloNotFoundException;
import edu.upc.dsa.models.*;
import java.util.*;

public interface Aeropuerto {

    public void añadirAvion(Avion avion);
    public void añadirVuelo(Vuelo vuelo) throws AvionNotFoundException;
    public void facturarMaleta(Maleta maleta, String vueloId) throws VueloNotFoundException;
    public List<Maleta> maletasFacturadas(Vuelo vuelo) throws VueloNotFoundException;

}
