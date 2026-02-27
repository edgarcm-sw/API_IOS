/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.lasalle.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.lasalle.controller.ControllerCalculadora;
import org.lasalle.model.OperacionesResponse;

/**
 *
 * @author edgar
 */
@Path("calculadora")
public class RestCalculadora {

    @GET
    @Path("operaciones")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getOperaciones(
            @QueryParam("a") Double a,
            @QueryParam("b") Double b) {

        if (a == null || b == null) {
            Gson gson = new Gson();
            String error = gson.toJson("Error: los parámetros 'a' y 'b' son requeridos");
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }

        ControllerCalculadora cc = new ControllerCalculadora();
        OperacionesResponse resultado = cc.getOperaciones(a, b);

        Gson gson = new Gson();
        String response = gson.toJson(resultado);

        return Response.ok(response).build();
    }
}
