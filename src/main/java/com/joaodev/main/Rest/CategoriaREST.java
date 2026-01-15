package com.joaodev.main.Rest;

import com.joaodev.main.DTO.Categoria.CategoriaResponseDTO;
import com.joaodev.main.DTO.Categoria.CriarCategoriaDTO;
import com.joaodev.main.Service.CategoriaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import lombok.AllArgsConstructor;
import org.jboss.resteasy.reactive.RestResponse;

@AllArgsConstructor
@ApplicationScoped
@Path("/api")
public class CategoriaREST {

    private final CategoriaService categoriaService;

    @POST
    @Path("/categorias")
    public RestResponse<CategoriaResponseDTO> criarCategoria(CriarCategoriaDTO dados) {
        try {
            return RestResponse.status(RestResponse.Status.CREATED, categoriaService.criarCategoria(dados));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GET
    @Path("/usuarios/{usuarioId}/categorias")
    public RestResponse<?> listarCategoriasUsuario(@PathParam("usuarioId") Long usuarioId) {
        try {
            return RestResponse.status(RestResponse.Status.OK, categoriaService.listarCategoriasUsuario(usuarioId));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PUT
    @Path("/categorias/{id}")
    public RestResponse<?> atualizarCategoria(@PathParam("id") Long id, CategoriaResponseDTO body) {
        try {
            return RestResponse.status(RestResponse.Status.OK, categoriaService.atualizarCategoria(id, body));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DELETE
    @Path("/categorias/{id}")
    public void deletarCategoria(@PathParam("id") Long id) {
        try {
            categoriaService.deletarCategoria(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
