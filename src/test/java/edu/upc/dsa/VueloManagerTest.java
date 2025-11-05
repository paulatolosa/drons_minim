package edu.upc.dsa;

import edu.upc.dsa.models.*;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class VueloManagerTest {

    private VueloManager manager;

    @Before
    public void setUp() {
        // Creem una nova instància del Singleton i inicialitzem dades
        manager = VueloManagerImpl.getInstance();

        VueloManagerImpl impl = (VueloManagerImpl) manager;
        impl.clear();

        // Per assegurar que cada test comença net
        manager.addDron("D1", "Phantom", "DJI", "P4");
        manager.addDron("D2", "Mavic", "DJI", "M3");
        manager.addPiloto("P1", "Joan", "Garcia");
        manager.addPiloto("P2", "Anna", "Lopez");

        // Afegim dades inicials
        manager.addDron("D1", "Phantom", "DJI", "P4");
        manager.addDron("D2", "Mavic", "DJI", "M3");
        manager.addPiloto("P1", "Joan", "Garcia");
        manager.addPiloto("P2", "Anna", "Lopez");
    }

    @Test
    public void testAddDronYPiloto() {
        List<Dron> drons = ((VueloManagerImpl) manager).horasDronesDesc();
        List<Piloto> pilots = ((VueloManagerImpl) manager).horasPilotosDesc();

        assertEquals(2, drons.size());
        assertEquals(2, pilots.size());
        assertEquals("D1", drons.get(0).getId());
        assertEquals("P1", pilots.get(0).getId());
    }

    @Test
    public void testGuardarYRepararDron() {
        manager.guardarDronAlmacen("D1");

        Dron d1 = ((VueloManagerImpl) manager).getDrones().get("D1");
        assertTrue(d1.isAlmacen());
        assertFalse(d1.isDisponible());

        manager.repararDron();

        assertFalse(d1.isAlmacen());
        assertTrue(d1.isDisponible());
    }

    @Test
    public void testAddReserva() {
        // Fem una reserva amb D1 i P1
        manager.addReserva("D1", "P1", "2025-11-05", "10:00", 2.0f, 41.38f, 2.17f, 41.40f, 2.18f);

        List<Vuelo> vuelosD1 = manager.vuelosDrones("D1");
        List<Vuelo> vuelosP1 = manager.vuelosPiloto("P1");

        assertEquals(1, vuelosD1.size());
        assertEquals(1, vuelosP1.size());

        Vuelo v = vuelosD1.get(0);
        assertEquals("D1", v.getIdDron());
        assertEquals("P1", v.getIdPiloto());

        Dron d = ((VueloManagerImpl) manager).getDrones().get("D1");
        Piloto p = ((VueloManagerImpl) manager).getPilotos().get("P1");

        assertEquals(2.0f, d.getHorasVuelo(), 0.001);
        assertEquals(2.0f, p.getHorasVuelo(), 0.001);
    }

    @Test
    public void testOrdenarPorHorasVuelo() {
        // Fem dues reserves per generar diferència d’hores
        manager.addReserva("D1", "P1", "2025-11-05", "10:00", 2.0f, 41.38f, 2.17f, 41.40f, 2.18f);
        manager.addReserva("D2", "P2", "2025-11-05", "15:00", 5.0f, 41.40f, 2.17f, 41.50f, 2.20f);

        List<Dron> drons = manager.horasDronesDesc();
        assertEquals("D2", drons.get(0).getId());  // D2 té més hores
        assertTrue(drons.get(0).getHorasVuelo() > drons.get(1).getHorasVuelo());
    }
}
