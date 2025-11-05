package edu.upc.dsa;

import edu.upc.dsa.models.Dron;
import edu.upc.dsa.models.Piloto;
import edu.upc.dsa.models.Vuelo;

import java.util.List;

public interface VueloManager {

public void addDron(String id, String nombre, String fabricante, String modelo);

public void addPiloto(String id, String nombre, String apellidos);

public List<Dron> horasDronesDesc();

public List<Piloto> horasPilotosDesc();

public void guardarDronAlmacen(String idDron);

public void repararDron();

public void addReserva(String idDron, String idPiloto, String dia, String hora, float duracion, float latIn, float lonIn, float latFin, float lonFin);

public List<Vuelo> vuelosPiloto(String idPiloto);

public List<Vuelo> vuelosDrones(String idDron);

}
