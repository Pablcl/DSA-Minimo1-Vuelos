package edu.upc.dsa;

import edu.upc.dsa.models.*;
import java.util.*;

public interface Aeropuerto {

    public void añadirAvion(Avion avion);
    public void añadirVuelo(Vuelo vuelo);
    public void facturarMaleta(Maleta maleta, String vueloId);
    public Stack<Maleta> maletasFacturadas(Vuelo vuelo);

}
