import edu.upc.dsa.*;
import edu.upc.dsa.exceptions.AvionNotFoundException;
import edu.upc.dsa.exceptions.VueloNotFoundException;
import edu.upc.dsa.models.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;
@SuppressWarnings("ALL")

public class AeropuertoImplTest {

    private Aeropuerto aeropuerto;

    @Before
    public void setUp(){
        aeropuerto = AeropuertoImpl.getInstance();

        Avion avion1 = new Avion("AV-001", "Boeing 747", "Iberia");
        Avion avion2 = new Avion("AV-002", "Airbus A320", "Vueling");
        aeropuerto.añadirAvion(avion1);
        aeropuerto.añadirAvion(avion2);

        try {
            Vuelo vuelo1 = new Vuelo("IB-123", "AV-001", "10:00", "12:00", "Barcelona", "Madrid");
            Vuelo vuelo2 = new Vuelo("VY-456", "AV-002", "15:00", "17:00", "Barcelona", "Paris");
            aeropuerto.añadirVuelo(vuelo1);
            aeropuerto.añadirVuelo(vuelo2);
        } catch (AvionNotFoundException e) {
            fail("La configuración de los vuelos iniciales falló: " + e.getMessage());
        }
    }

    @After
    public void tearDown() {
        aeropuerto = null;
    }

    @Test
    public void testAñadirVueloCorrectamente() throws AvionNotFoundException {
        Avion avionNuevo = new Avion("AV-003", "Boeing 787", "Air Europa");
        aeropuerto.añadirAvion(avionNuevo);

        Vuelo vueloNuevo = new Vuelo("AE-789", "AV-003", "08:00", "10:00", "Madrid", "Lisboa");
        aeropuerto.añadirVuelo(vueloNuevo);
    }

    @Test(expected = AvionNotFoundException.class)
    public void testAñadirVueloConAvionInexistente() throws AvionNotFoundException {
        Vuelo vueloFallido = new Vuelo("FAIL-001", "AV-999", "00:00", "01:00", "Nowhere", "Anywhere");
        aeropuerto.añadirVuelo(vueloFallido);
    }

    @Test
    public void testFacturarMaletaYConsultar() throws VueloNotFoundException {
        Maleta maleta = new Maleta();
        aeropuerto.facturarMaleta(maleta, "IB-123");

        Vuelo vueloConsulta = new Vuelo();
        vueloConsulta.setvueloId("IB-123");
        List<Maleta> maletasFacturadas = aeropuerto.maletasFacturadas(vueloConsulta);

        assertEquals(1, maletasFacturadas.size());
        assertNotNull(maletasFacturadas.get(0).getId());
        assertTrue(maletasFacturadas.get(0).getId().startsWith("BAG-"));
    }

    @Test(expected = VueloNotFoundException.class)
    public void testFacturarMaletaVueloInexistente() throws VueloNotFoundException {
        Maleta maleta = new Maleta();
        aeropuerto.facturarMaleta(maleta, "NON-EXISTENT-FLIGHT");
    }

    @Test(expected = VueloNotFoundException.class)
    public void testConsultarMaletasVueloInexistente() throws VueloNotFoundException {
        Vuelo vueloInexistente = new Vuelo();
        vueloInexistente.setvueloId("NON-EXISTENT-FLIGHT");
        aeropuerto.maletasFacturadas(vueloInexistente);
    }
}