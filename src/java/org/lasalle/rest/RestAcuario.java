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
import org.lasalle.controller.ControllerAcuario;
import org.lasalle.model.PeceraPanoramicaResponse;


@Path("acuario")
public class RestAcuario {

    @GET
    @Path("calcularPecera")
    @Produces(MediaType.APPLICATION_JSON)
    public Response calcularPecera(
            @QueryParam("largo") double largo,
            @QueryParam("ancho") double ancho,
            @QueryParam("alto") double alto) {
        ControllerAcuario ca = new ControllerAcuario();
        PeceraPanoramicaResponse pecera = ca.calcularPecera(largo, ancho, alto);
        Gson gson = new Gson();
        String response = gson.toJson(pecera);
        return Response.ok(response).build();
    }
}