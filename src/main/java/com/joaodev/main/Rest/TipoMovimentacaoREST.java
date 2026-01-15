package com.joaodev.main.Rest;

import com.joaodev.main.Entidade.TipoMovimentacao;
import com.joaodev.main.Service.TipoMovimentacaoService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import lombok.AllArgsConstructor;
import org.jboss.resteasy.reactive.RestResponse;

@AllArgsConstructor
@ApplicationScoped
@Path("/api/tipos-movimentacao")
public class TipoMovimentacaoREST {

    private final TipoMovimentacaoService service;

    @GET
    public RestResponse<?> listar() {
        return RestResponse.ok(service.listar());
    }
}
