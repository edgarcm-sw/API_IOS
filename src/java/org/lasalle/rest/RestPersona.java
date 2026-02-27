/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.lasalle.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import org.lasalle.controller.ControllerPersona;
import org.lasalle.model.Persona;

/**
 *
 * @author edgar
 */

@Path("persona")
public class RestPersona {
    
    @GET
    @Path("getAll")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        List<Persona> lista = new ArrayList<>();
        ControllerPersona cp = new ControllerPersona();
        lista = cp.getAllPeople();
        Gson gson = new Gson();
        String response = gson.toJson(lista);
        return Response.ok(response).build();
    }
}
