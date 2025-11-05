package edu.upc.dsa.services;

import edu.upc.dsa.AeropuertoImpl;
import edu.upc.dsa.exceptions.AvionNotFoundException;
import edu.upc.dsa.models.Avion;
import edu.upc.dsa.models.Vuelo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Api(value = "/aeropuerto", description = "Endpoint to Aeropuerto Service")
@Path("/aeropuerto")
public class AeropuertoService {

    private final AeropuertoImpl aero;

    public AeropuertoService() {
        this.aero = AeropuertoImpl.getInstance();

        if (this.aero.getNumAviones() == 0) {
            // Añadir aviones de prueba
            this.aero.añadirAvion(new Avion("A380-800", "Airbus A380-800", "Emirates"));
            this.aero.añadirAvion(new Avion("B747-400", "Boeing 747-400", "Lufthansa"));
            this.aero.añadirAvion(new Avion("A320-200", "Airbus A320-200", "Vueling"));
        }

        if (this.aero.getNumVuelos() == 0) {
            // Añadir vuelos de prueba
            try {
                this.aero.añadirVuelo(new Vuelo("EK186", "15:10", "17:40", "A380-800", "Barcelona (BCN)", "Dubai (DXB)"));
                this.aero.añadirVuelo(new Vuelo("LH1127", "09:30", "11:45", "B747-400", "Barcelona (BCN)", "Frankfurt (FRA)"));
                this.aero.añadirVuelo(new Vuelo("VY1002", "07:15", "08:40", "A320-200", "Barcelona (BCN)", "Madrid (MAD)"));
            } catch (AvionNotFoundException e) {
                // En este entorno controlado, esta excepción no debería ocurrir.
                e.printStackTrace();
            }
        }
    }

    @POST
    @ApiOperation(value = "Añadir un nuevo avión", notes = "Añade un nuevo avión al sistema")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Successful", response = Avion.class),
            @ApiResponse(code = 500, message = "Validation Error")
    })
    @Path("/aviones")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response newAvion(Avion avion) {
        if (avion.getAvionId() == null || avion.getModelo() == null || avion.getCompañia() == null) {
            return Response.status(500).entity("Campos incompletos").build();
        }
        this.aero.añadirAvion(avion);
        return Response.status(201).entity(avion).build();
    }

    @POST
    @ApiOperation(value = "Añadir un nuevo vuelo", notes = "Añade un nuevo vuelo al sistema")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Successful", response = Vuelo.class),
            @ApiResponse(code = 404, message = "Avion not found"),
            @ApiResponse(code = 500, message = "Validation Error")
    })
    @Path("/vuelos")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response newVuelo(Vuelo vuelo) {
        if (vuelo.getvueloId() == null || vuelo.getAvion() == null) {
            return Response.status(500).entity("Campos incompletos").build();
        }
        try {
            this.aero.añadirVuelo(vuelo);
            return Response.status(201).entity(vuelo).build();
        } catch (AvionNotFoundException e) {
            return Response.status(404).entity(e.getMessage()).build();
        }
    }
}
