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
import org.lasalle.controller.ControllerEjercicios;
import org.lasalle.model.CirculoResponse;
import org.lasalle.model.TrianguloisoscelesResponse;

/**
 *
 * @author edgar
 */

@Path("geometria")
public class RestEjercicios {

    @GET
    @Path("circulo")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAreaCirculo(@QueryParam("radio") Double radio) {

        if (radio == null) {
            Gson gson = new Gson();
            String error = gson.toJson("Error: el parámetro 'radio' es requerido");
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }

        ControllerEjercicios cg = new ControllerEjercicios();
        CirculoResponse resultado = cg.getAreaCirculo(radio);

        Gson gson = new Gson();
        String response = gson.toJson(resultado);

        return Response.ok(response).build();
    }

    @GET
    @Path("triangulo-isosceles")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAreaTrianguloIsosceles(
            @QueryParam("base") Double base,
            @QueryParam("lado") Double lado) {

        if (base == null || lado == null) {
            Gson gson = new Gson();
            String error = gson.toJson("Error: los parámetros 'base' y 'lado' son requeridos");
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }

        ControllerEjercicios cg = new ControllerEjercicios();
        TrianguloisoscelesResponse resultado = cg.getAreaTrianguloIsosceles(base, lado);

        Gson gson = new Gson();
        String response = gson.toJson(resultado);

        return Response.ok(response).build();
    }
}