package edu.upc.dsa;

import edu.upc.dsa.models.*;
import edu.upc.dsa.exceptions.*;
import java.util.*;
import org.apache.log4j.Logger;

public class VueloManagerImpl implements VueloManager {

    private static final Logger logger = Logger.getLogger(VueloManagerImpl.class);
    private static VueloManagerImpl instance;

    // --- Estructures internes ---
    private Map<String, Dron> drones;
    private Map<String, Piloto> pilotos;
    private List<Vuelo> vuelos;
    private Queue<Dron> almacen;

    // --- Constructor privat (patró Singleton) ---
    private VueloManagerImpl() {
        this.drones = new HashMap<>();
        this.pilotos = new HashMap<>();
        this.vuelos = new ArrayList<>();
        this.almacen = new LinkedList<>();
        logger.info("Instància de VueloManagerImpl creada correctament.");
    }

    // --- Patró Singleton ---
    public static VueloManagerImpl getInstance() {
        if (instance == null) {
            instance = new VueloManagerImpl();
            logger.info("S'ha creat la instància Singleton de VueloManagerImpl.");
        }
        return instance;
    }

    // --- Implementació dels mètodes de la interfície ---

    @Override
    public void addDron(String id, String nombre, String fabricante, String modelo) {
        logger.info("addDron: id=" + id + ", nombre=" + nombre + ", fabricante=" + fabricante + ", modelo=" + modelo);

        if (drones.containsKey(id)) {
            logger.error("Error: ja existeix un dron amb l'id '" + id + "'");
            return;
        }

        Dron d = new Dron(id, nombre, fabricante, modelo);
        d.setDisponible(true);
        d.setAlmacen(false);
        d.setHorasVuelo(0f);
        drones.put(id, d);

        logger.info("Dron '" + id + "' afegit correctament.");
    }

    @Override
    public void addPiloto(String id, String nombre, String apellidos) {
        logger.info("addPiloto: id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos);

        if (pilotos.containsKey(id)) {
            logger.error("Error: ja existeix un pilot amb l'id '" + id + "'");
            return;
        }

        Piloto p = new Piloto(id, nombre, apellidos);
        p.setHorasVuelo(0f);
        p.setDisponible(true);
        pilotos.put(id, p);

        logger.info("Pilot '" + id + "' afegit correctament.");
    }

    @Override
    public List<Dron> horasDronesDesc() {
        logger.info("horasDronesDesc() cridat.");
        List<Dron> list = new ArrayList<>(drones.values());
        list.sort((a, b) -> Float.compare(b.getHorasVuelo(), a.getHorasVuelo()));
        logger.info("S'ha retornat la llista de drons ordenats per hores de vol (descendent).");
        return list;
    }

    @Override
    public List<Piloto> horasPilotosDesc() {
        logger.info("horasPilotosDesc() cridat.");
        List<Piloto> list = new ArrayList<>(pilotos.values());
        list.sort((a, b) -> Float.compare(b.getHorasVuelo(), a.getHorasVuelo()));
        logger.info("S'ha retornat la llista de pilots ordenats per hores de vol (descendent).");
        return list;
    }

    @Override
    public void guardarDronAlmacen(String idDron) {
        logger.info("guardarDronAlmacen(id=" + idDron + ")");
        Dron d = drones.get(idDron);

        if (d == null) {
            logger.error("Error: dron amb id '" + idDron + "' no trobat.");
            return;
        }

        if (d.isAlmacen()) {
            logger.warn("El dron '" + idDron + "' ja està al magatzem.");
            return;
        }

        d.setDisponible(false);
        d.setAlmacen(true);
        almacen.add(d);

        logger.info("Dron '" + idDron + "' guardat al magatzem correctament.");
    }

    @Override
    public void repararDron() {
        logger.info("repararDron() cridat.");

        if (almacen.isEmpty()) {
            logger.warn("No hi ha drons al magatzem per reparar.");
            return;
        }

        Dron d = almacen.poll();
        d.setAlmacen(false);
        d.setDisponible(true);

        logger.info("Dron '" + d.getId() + "' reparat i ara està disponible.");
    }

    @Override
    public void addReserva(String idDron, String idPiloto, String dia, String hora, float duracion, float latIn, float lonIn, float latFin, float lonFin) {
        logger.info("addReserva: dron=" + idDron + ", piloto=" + idPiloto + ", dia=" + dia + ", hora=" + hora + ", duracion=" + duracion);

        Dron d = drones.get(idDron);
        Piloto p = pilotos.get(idPiloto);

        if (d == null || p == null) {
            logger.error("Error: el dron o el pilot no existeixen (dron=" + idDron + ", piloto=" + idPiloto + ")");
            return;
        }

        if (d.isAlmacen() || !d.isDisponible()) {
            logger.error("Error: el dron '" + idDron + "' no està operatiu (en magatzem o no disponible).");
            return;
        }

        // Comprovació simple de solapament d'hores: comparem amb idDron / idPiloto dels vols existents
        for (Vuelo v : vuelos) {
            if (v.getIdDron().equals(idDron) || v.getIdPiloto().equals(idPiloto)) {
                logger.warn("Possible solapament de vol detectat amb altres reserves (vol amb mateix dron o pilot).");
                // Si vols prohibir completament el solapament, fes 'return' o llança excepció aquí.
            }
        }

        // Creem el Vuelo amb ids (segons la teva classe Vuelo actual)
        Vuelo nuevoVuelo = new Vuelo(idDron, idPiloto, dia, hora, duracion, latIn, lonIn, latFin, lonFin);
        vuelos.add(nuevoVuelo);

        // Actualitzar hores totals mitjançant getters/setters
        d.setHorasVuelo(d.getHorasVuelo() + duracion);
        p.setHorasVuelo(p.getHorasVuelo() + duracion);

        logger.info("Reserva creada correctament per al dron '" + idDron + "' i pilot '" + idPiloto + "'.");
    }

    @Override
    public List<Vuelo> vuelosPiloto(String idPiloto) {
        logger.info("vuelosPiloto(idPiloto=" + idPiloto + ")");
        List<Vuelo> res = new ArrayList<>();
        for (Vuelo v : vuelos) {
            if (v.getIdPiloto().equals(idPiloto)) res.add(v);
        }
        logger.info("S'han trobat " + res.size() + " vols per al pilot '" + idPiloto + "'.");
        return res;
    }

    @Override
    public List<Vuelo> vuelosDrones(String idDron) {
        logger.info("vuelosDron(idDron=" + idDron + ")");
        List<Vuelo> res = new ArrayList<>();
        for (Vuelo v : vuelos) {
            if (v.getIdDron().equals(idDron)) res.add(v);
        }
        logger.info("S'han trobat " + res.size() + " vols per al dron '" + idDron + "'.");
        return res;
    }

    // --- Mètodes auxiliars per a testing ---
    public void clear() {
        drones.clear();
        pilotos.clear();
        vuelos.clear();
        almacen.clear();
    }

    public Map<String, Dron> getDrones() {
        return drones;
    }

    public Map<String, Piloto> getPilotos() {
        return pilotos;
    }

    public List<Vuelo> getVuelos() {
        return vuelos;
    }

    public Queue<Dron> getAlmacen() {
        return almacen;
    }

}
