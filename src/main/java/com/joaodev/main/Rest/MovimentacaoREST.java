package com.joaodev.main.Rest;


import com.joaodev.main.DTO.Categoria.CategoriaValorDTO;
import com.joaodev.main.DTO.Conta.ContaValorDTO;
import com.joaodev.main.DTO.Movimentacao.EditarMovimentacaoDTO;
import com.joaodev.main.DTO.Movimentacao.MovimentacaoDTO;
import com.joaodev.main.DTO.Movimentacao.MovimentacaoResponseDTO;
import com.joaodev.main.Service.MovimentacaoService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import lombok.AllArgsConstructor;
import org.jboss.resteasy.reactive.RestResponse;

import java.math.BigDecimal;
import java.util.List;


@AllArgsConstructor
@ApplicationScoped
@Path("/api")
public class MovimentacaoREST {

    final private MovimentacaoService movimentacaoService;

    @POST
    @Path("/movimentacoes")
    public RestResponse<?> criarMovimentacao(MovimentacaoDTO dados){
        try {
            return RestResponse.status(RestResponse.Status.OK, movimentacaoService.criarMov(dados));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GET
    @Path("/usuarios/{usuarioId}/movimentacoes")
    public RestResponse<List<MovimentacaoResponseDTO>> listarMovimentacao(@PathParam("usuarioId") Long id){
        try {
            return RestResponse.status(RestResponse.Status.OK, movimentacaoService.listarMovimentacoes(id));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GET
    @Path("/usuarios/{usuarioId}/movimentacoes/{mes}/{ano}")
    public RestResponse<List<MovimentacaoResponseDTO>> listarMovimentacao(@PathParam("usuarioId") Long id, @PathParam("mes") int mes, @PathParam("ano") int ano){
        if (mes < 1 || mes > 12) {
            throw new BadRequestException("Mês deve estar entre 1 e 12");
        }

        try {
            return RestResponse.status(RestResponse.Status.OK, movimentacaoService.listarMovimentacoes(id));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PUT
    @Path("/movimentacoes/{idMovimentacao}")
    public RestResponse<MovimentacaoResponseDTO> editarMovimentacao(@PathParam("idMovimentacao") Long idMovimentacao, EditarMovimentacaoDTO dto){
        try {
            return RestResponse.status(RestResponse.Status.OK, movimentacaoService.editarMovimentacao(idMovimentacao,dto));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GET
    @Path("/usuario/{idUsuario}/totalvalorGasto")
    public BigDecimal totalValorGasto(@PathParam("idUsuario") Long idUsuario){
        try {
            return movimentacaoService.verificartotalValorGasto(idUsuario);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GET
    @Path("/usuario/{idUsuario}/listaContasGastos")
    public RestResponse<List<ContaValorDTO>> listarValoresGastosConta(@PathParam("idUsuario") Long idUsuario){
        try {
            return RestResponse.status(RestResponse.Status.OK, movimentacaoService.listarValoresGastosConta(idUsuario));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GET
    @Path("/usuario/{idUsuario}/ListaGastosCategoria")
    public RestResponse<List<CategoriaValorDTO>> listarValoresCategorias(@PathParam("idUsuario") Long idUsuario){
        try {
            return RestResponse.status(RestResponse.Status.OK, movimentacaoService.listarValoresCategorias(idUsuario));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @DELETE
    @Path("/movimentacoes")
    public void deletarMovimentacao(){
        try {

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
