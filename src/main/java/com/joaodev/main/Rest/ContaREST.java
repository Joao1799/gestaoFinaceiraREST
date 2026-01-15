package com.joaodev.main.Rest;


import com.joaodev.main.DTO.Conta.ContaResponseDTO;
import com.joaodev.main.DTO.Conta.CriarContaDTO;
import com.joaodev.main.Entidade.Conta;
import com.joaodev.main.Service.ContaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import lombok.AllArgsConstructor;
import org.jboss.resteasy.reactive.RestResponse;

import java.math.BigDecimal;

@AllArgsConstructor
@ApplicationScoped
@Path("/api")
public class ContaREST {

    final ContaService contaService;

    @POST
    @Path("/contas")
    public RestResponse<ContaResponseDTO> criarConta(CriarContaDTO dados){
        try {
            return RestResponse.status(RestResponse.Status.CREATED,contaService.criarConta(dados));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @GET
    @Path("/usuario/{idUser}/contas")
    public RestResponse<?> listarContas(@PathParam("idUser") Long idUser) {
        try {
            return RestResponse.status(RestResponse.Status.OK,contaService.listarConstaUser(idUser));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @GET
    @Path("/usuario/{idUser}/valorTotalContas")
    public RestResponse<BigDecimal> valorTotalContas(@PathParam("idUser") Long idUser) {
        return RestResponse.ok(contaService.valorTotalContas(idUser));
    }


    @PUT
    @Path("/contas/{idConta}")
    public RestResponse<?> editarConta(@PathParam("idConta") Long idConta, ContaResponseDTO body) {
        try {
            return RestResponse.status(RestResponse.Status.OK,contaService.editarConta(idConta,body));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @DELETE
    @Path("/contas/{idConta}")
    public void deletarConta(@PathParam("idConta") Long idConta) {
        try {
            contaService.deleteConta(idConta);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
