package edu.upc.dsa.services;

import edu.upc.dsa.VueloManager;
import edu.upc.dsa.VueloManagerImpl;
import edu.upc.dsa.models.Dron;
import edu.upc.dsa.models.Vuelo;
import edu.upc.dsa.models.Piloto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Date;
import java.util.List;

@Api(value = "/vuelos", description = "Endpoint to Drone Management Service")
@Path("/vuelos")
public class VuelosService {

    private VueloManager manager;

    public VuelosService() {
        this.manager = VueloManagerImpl.getInstance();

        // Dades de prova
        if (((VueloManagerImpl) manager).getDrones().isEmpty()) {
            manager.addDron("D1", "Phantom", "DJI", "P4");
            manager.addDron("D2", "Mavic", "DJI", "M3");
            manager.addPiloto("P1", "Joan", "Garcia");
            manager.addPiloto("P2", "Anna", "Lopez");
        }
    }

    // POST /vuelos/dron/ --> afegir un dron
    @POST
    @ApiOperation(value = "Add a new Dron", notes = "Creates a new Dron in the system")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Dron created successfully", response = Dron.class),
            @ApiResponse(code = 500, message = "Validation Error")
    })
    @Path("/dron")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addDron(Dron dron) {
        if (dron.getId() == null || dron.getNombre() == null || dron.getFabricante() == null || dron.getModelo() == null)
            return Response.status(500).entity("Missing fields").build();

        manager.addDron(dron.getId(), dron.getNombre(), dron.getFabricante(), dron.getModelo());
        return Response.status(201).entity(dron).build();
    }

    // POST /vuelos/piloto --> Afegir pilot
    @POST
    @ApiOperation(value = "Add a new Pilot", notes = "Creates a new Pilot in the system")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Pilot created successfully", response = Piloto.class),
            @ApiResponse(code = 500, message = "Validation Error")
    })
    @Path("/piloto")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addPiloto(Piloto piloto) {
        if (piloto.getId() == null || piloto.getNombre() == null || piloto.getApellidos() == null)
            return Response.status(500).entity("Missing fields").build();

        manager.addPiloto(piloto.getId(), piloto.getNombre(), piloto.getApellidos());
        return Response.status(201).entity(piloto).build();
    }


    // POST /vuelos/reserva --> Crear reserva
    @POST
    @ApiOperation(value = "Add a new Flight Reservation", notes = "Creates a new flight plan for a drone and pilot")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Reservation created successfully", response = Vuelo.class),
            @ApiResponse(code = 404, message = "Dron or Pilot not found"),
            @ApiResponse(code = 500, message = "Validation Error")
    })
    @Path("/reserva")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addReserva(Vuelo vuelo) {
        if (vuelo.getIdDron() == null || vuelo.getIdPiloto() == null)
            return Response.status(500).entity("Missing dron or pilot id").build();

        manager.addReserva(
                vuelo.getIdDron(),
                vuelo.getIdPiloto(),
                vuelo.getDia(),
                vuelo.getHora(),
                vuelo.getDuración(),
                vuelo.getLatIn(),
                vuelo.getLonIn(),
                vuelo.getLatFin(),
                vuelo.getLonFin()
        );

        return Response.status(201).entity(vuelo).build();
    }


    // GET /vuelos/drones --> Llista drons ordenats per hores de vol (descendent)
    @GET
    @ApiOperation(value = "Get all Drones ordered by flight hours (desc)", notes = "Returns a list of drones sorted by flight hours descending")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = Dron.class, responseContainer = "List")
    })
    @Path("/drones")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDronesOrdenados() {
        List<Dron> drones = manager.horasDronesDesc();
        GenericEntity<List<Dron>> entity = new GenericEntity<List<Dron>>(drones) {};
        return Response.status(200).entity(entity).build();
    }

}




