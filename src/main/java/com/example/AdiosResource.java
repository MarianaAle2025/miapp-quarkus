package com.example;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/adios")
public class AdiosResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String adios() {
        return "Adiós, gracias por visitar este endpoint 😊";
    }
}
