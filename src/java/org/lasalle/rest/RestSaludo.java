/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.lasalle.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 *
 * @author edgar
 */
@Path("saludo")
public class RestSaludo {
    
    // Declaramos el endpoint de tipo get
    @GET
    @Path("saludar")
    @Produces(MediaType.APPLICATION_JSON)
    public Response saludar() {
        int a = 5;
        int b = 8;
        int result = a + b;
        
        String out = """
                     {"respuesta": "La suma de %s + %s es igual a %s"}
                     """;

        out = String.format(out, a, b, result);
        
        return Response.ok(out).build();
    }
    
    // Declaramos el endpoint de tipo get
    @GET
    @Path("saludar2")
    @Produces(MediaType.APPLICATION_JSON)
    public Response saludar2(@QueryParam("nombre") String nombre) {
        
        String out = """
                     {"respuesta": "Hola %s"}
                     """;

        out = String.format(out, nombre);
        
        return Response.ok(out).build();
    }
}
