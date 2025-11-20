package com.example;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/usuarios")
public class UsuarioResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Usuario> listarUsuarios() {
        return Usuario.listAll();
    }

    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Usuario agregarUsuario(Usuario usuario) {
        usuario.persist();
        return usuario;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Usuario actualizarUsuario(@PathParam("id") Long id, Usuario data) {
        Usuario usuario = Usuario.findById(id);
        if (usuario == null) {
            throw new WebApplicationException("Usuario no encontrado", 404);
        }
        usuario.nombre = data.nombre;
        usuario.rol = data.rol;
        usuario.estado = data.estado;
        return usuario;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void eliminarUsuario(@PathParam("id") Long id) {
        Usuario.deleteById(id);
    }
}
