import edu.upc.dsa.AeropuertoImpl;
import edu.upc.dsa.models.*;
import org.apache.log4j.Logger;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.util.*;

public class AeropuertoImplTest {

    private static final Logger logger = Logger.getLogger(AeropuertoImplTest.class);

    AeropuertoImpl aero;

    @Before
    public void setUp(){
        logger.info("iniciando Test");
        aero = AeropuertoImpl.getInstance();
    }

    @After
    public void tearDown() {
        aero = null;
    }

    @Test
    public void testAddOrder(){

    }

    @Test
    public void testDeliverOrder() {

    }
}
