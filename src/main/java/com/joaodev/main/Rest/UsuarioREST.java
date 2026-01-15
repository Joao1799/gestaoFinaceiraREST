package com.joaodev.main.Rest;


import com.joaodev.main.DTO.Usuario.CriarUsuarioDTO;
import com.joaodev.main.DTO.Usuario.LoginUsuarioDTO;
import com.joaodev.main.Entidade.Usuario;
import com.joaodev.main.Service.UsuarioService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import lombok.AllArgsConstructor;
import org.jboss.resteasy.reactive.RestResponse;

@AllArgsConstructor
@ApplicationScoped
@Path("/api")
public class UsuarioREST {

    final UsuarioService usuarioService;

    @POST
    @Path("/usuario")
    public RestResponse<Usuario>cadastrarUsuario(CriarUsuarioDTO dados){
        try {
            return RestResponse.status(RestResponse.Status.CREATED, usuarioService.AddUsuario(dados));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @POST
    @Path("/login")
    public RestResponse<?> login(LoginUsuarioDTO dados) {
        try {
            return RestResponse.ok(usuarioService.login(dados));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GET
    @Path("/usuario/{id}")
    public RestResponse<?> buscarUsuario(@PathParam("id") Long id) {
        try {
            return RestResponse.status(RestResponse.Status.OK, usuarioService.BuscarUsuario(id));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PATCH
    @Path("/usuario/{id}")
    public RestResponse<?> editarUsuario(@PathParam("id") Long id, CriarUsuarioDTO body) {
        try {
            return RestResponse.status(RestResponse.Status.OK, usuarioService.EditarUsuario(id,body));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
