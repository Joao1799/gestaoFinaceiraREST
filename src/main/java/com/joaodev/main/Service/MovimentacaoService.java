package com.joaodev.main.Service;

import com.joaodev.main.DTO.Categoria.CategoriaResponseDTO;
import com.joaodev.main.DTO.Categoria.CategoriaValorDTO;
import com.joaodev.main.DTO.Conta.ContaResponseDTO;
import com.joaodev.main.DTO.Conta.ContaValorDTO;
import com.joaodev.main.DTO.Movimentacao.EditarMovimentacaoDTO;
import com.joaodev.main.DTO.Movimentacao.MovimentacaoDTO;
import com.joaodev.main.DTO.Movimentacao.MovimentacaoResponseDTO;
import com.joaodev.main.Entidade.*;
import com.joaodev.main.Entidade.utils.NaturezaMovimentacao;
import com.joaodev.main.Repositorio.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@ApplicationScoped
public class MovimentacaoService {
    private final UsuarioRepository usuarioRepository;
    private final ContaRepository contaRepository;
    private final CategoriaRepository categoriaRepository;
    private final TipoMovimentacaoRepository tipoMovimentacaoRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    @Transactional
    public MovimentacaoResponseDTO criarMov(MovimentacaoDTO dados) {

        if (dados == null) {
            throw new RuntimeException("Dados da movimentação não informados");
        }

        Usuario usuario = usuarioRepository.findById(dados.getUsuarioId());
        Conta conta = contaRepository.findById(dados.getContaId());
        Categoria categoria = categoriaRepository.findById(dados.getCategoriaId());
        TipoMovimentacao tipoMovimentacao = tipoMovimentacaoRepository.findById(2L);
        BigDecimal valor = dados.getValor();

        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        if (conta == null) {
            throw new RuntimeException("Conta não encontrada");
        }

        if (categoria == null) {
            throw new RuntimeException("Categoria não encontrada");
        }


        conta.setSaldo(conta.getSaldo().subtract(valor));

        Movimentacao movimentacao = Movimentacao.builder()
                .descricao(dados.getDescricao())
                .data(dados.getData())
                .valor(valor)
                .usuario(usuario)
                .conta(conta)
                .categoria(categoria)
                .tipoMovimentacao(tipoMovimentacao)
                .build();

        movimentacaoRepository.persist(movimentacao);

        return MovimentacaoResponseDTO.builder()
                .id(movimentacao.getId())
                .descricao(movimentacao.getDescricao())
                .data(movimentacao.getData())
                .valor(movimentacao.getValor())
                .conta(
                        ContaResponseDTO.builder()
                                .id(conta.getId())
                                .nome(conta.getNome())
                                .tipoConta(conta.getTipoConta())
                                .saldo(conta.getSaldo())
                                .icone(conta.getIcone())
                                .hashCor(conta.getHashCor())
                                .idUsuario(usuario.getId())
                                .build()
                )
                .categoria(
                        CategoriaResponseDTO.builder()
                                .id(categoria.getId())
                                .nome(categoria.getNome())
                                .icone(categoria.getIcone())
                                .hashCor(categoria.getHashCor())
                                .build()
                )
                .build();
    }



    public List<MovimentacaoResponseDTO> listarMovimentacoes(Long id){
        List<Movimentacao> listaEntidade = movimentacaoRepository.find("usuario.id",id ).stream().toList();

        return listaEntidade.stream()
                .map(indice -> MovimentacaoResponseDTO.builder()
                        .id(indice.getId())
                        .descricao(indice.getDescricao())
                        .data(indice.getData())
                        .valor(indice.getValor())
                        .conta(
                                ContaResponseDTO.builder()
                                        .id(indice.getConta().getId())
                                        .nome(indice.getConta().getNome())
                                        .tipoConta(indice.getConta().getTipoConta())
                                        .saldo(indice.getConta().getSaldo())
                                        .icone(indice.getConta().getIcone())
                                        .hashCor(indice.getConta().getHashCor())
                                        .idUsuario(indice.getConta().getUsuario().getId())
                                        .build()
                        )
                        .categoria(
                                CategoriaResponseDTO.builder()
                                        .id(indice.getCategoria().getId())
                                        .nome(indice.getCategoria().getNome())
                                        .icone(indice.getCategoria().getIcone())
                                        .hashCor(indice.getCategoria().getHashCor())
                                        .build()
                        )
                        .build()
                )
                .toList();

    }

    public List<MovimentacaoResponseDTO> listarMovimentacaoMes(Long idUsuario,int mes, int ano){
        if (idUsuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        if (mes <= 0) {
            throw new RuntimeException("Mes não pode ser menor que zero");
        }
        if (ano <= 0) {
            throw new RuntimeException("Ano não pode ser menor que zero");
        }
        List<Movimentacao> listaMovsData = movimentacaoRepository.buscarPorMes(idUsuario,mes, ano).stream().toList();

        if (listaMovsData == null) {
            throw new RuntimeException("Usuario não possui movimentações nesta Data.");
        }

        return listaMovsData.stream()
                .map(indice -> MovimentacaoResponseDTO.builder()
                        .id(indice.getId())
                        .descricao(indice.getDescricao())
                        .data(indice.getData())
                        .valor(indice.getValor())
                        .conta(
                                ContaResponseDTO.builder()
                                        .id(indice.getConta().getId())
                                        .nome(indice.getConta().getNome())
                                        .tipoConta(indice.getConta().getTipoConta())
                                        .saldo(indice.getConta().getSaldo())
                                        .icone(indice.getConta().getIcone())
                                        .hashCor(indice.getConta().getHashCor())
                                        .idUsuario(indice.getConta().getUsuario().getId())
                                        .build()
                        )
                        .categoria(
                                CategoriaResponseDTO.builder()
                                        .id(indice.getCategoria().getId())
                                        .nome(indice.getCategoria().getNome())
                                        .icone(indice.getCategoria().getIcone())
                                        .hashCor(indice.getCategoria().getHashCor())
                                        .build()
                        )
                        .build()
                )
                .toList();
    }

    @Transactional
    public MovimentacaoResponseDTO editarMovimentacao(Long idMovimentacao, EditarMovimentacaoDTO dto) {

        if (dto == null) {
            throw new RuntimeException("DTO não informado");
        }

        TipoMovimentacao tipoMovimentacao = tipoMovimentacaoRepository.findById(2L);

        Movimentacao mov = movimentacaoRepository.findById(idMovimentacao);
        if (mov == null) {
            throw new RuntimeException("Movimentação não encontrada");
        }

        Conta contaAtual= mov.getConta();
        BigDecimal valorAntigo = mov.getValor();


        //REVERTER MODIFICACAO ANTIGA → DEVOLVE 100% PARA A CONTA ORIGEM
        contaAtual.setSaldo(contaAtual.getSaldo().add(valorAntigo));

        Conta contaModificada = contaRepository.findById(dto.getContaId());
        Categoria novaCategoria = categoriaRepository.findById(dto.getCategoriaId());

        if (contaModificada == null) {
            throw new RuntimeException("Conta destino não encontrada");
        }

        if (novaCategoria == null) {
            throw new RuntimeException("Categoria não encontrada");
        }

        BigDecimal valorNovo = dto.getValor();

        // Se mudou de conta
        if (!contaAtual.getId().equals(contaModificada.getId())) {

            // reversão já ficou na antiga
            // aplicar novo impacto na nova
            if (contaModificada.getSaldo().compareTo(valorNovo) < 0) {
                throw new RuntimeException("Saldo insuficiente na nova conta");
            }

            contaModificada.setSaldo(contaModificada.getSaldo().subtract(valorNovo));
            contaRepository.persist(contaModificada);

        } else {

            // MESMA CONTA: aplica diferença
            if (contaModificada.getSaldo().compareTo(valorNovo) < 0) {
                throw new RuntimeException("Saldo insuficiente na conta");
            }

            contaModificada.setSaldo(contaModificada.getSaldo().subtract(valorNovo));
        }

        // 3. ATUALIZAR CAMPOS PERMITIDOS
        mov.setDescricao(dto.getDescricao());
        mov.setData(dto.getData());
        mov.setValor(valorNovo);
        mov.setConta(contaModificada);
        mov.setCategoria(novaCategoria);

        movimentacaoRepository.persist(mov);
        contaRepository.persist(contaAtual);

        return MovimentacaoResponseDTO.builder()
                .id(mov.getId())
                .descricao(mov.getDescricao())
                .data(mov.getData())
                .valor(mov.getValor())
                .conta(
                        ContaResponseDTO.builder()
                                .id(contaModificada.getId())
                                .nome(contaModificada.getNome())
                                .tipoConta(contaModificada.getTipoConta())
                                .saldo(contaModificada.getSaldo())
                                .icone(contaModificada.getIcone())
                                .hashCor(contaModificada.getHashCor())
                                .idUsuario(contaModificada.getUsuario().getId())
                                .build()
                )
                .categoria(
                        CategoriaResponseDTO.builder()
                                .id(novaCategoria.getId())
                                .nome(novaCategoria.getNome())
                                .icone(novaCategoria.getIcone())
                                .hashCor(novaCategoria.getHashCor())
                                .build()
                )
                .build();
    }

    public BigDecimal verificartotalValorGasto(Long idUsuario){
        if (idUsuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        return movimentacaoRepository.somaGastosPorUsuario(idUsuario);
    };


    public List<ContaValorDTO> listarValoresGastosConta(Long idUsuario){
        if (idUsuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        return movimentacaoRepository.listarGastosPorContaUsuario(idUsuario);
    };

    public List<CategoriaValorDTO> listarValoresCategorias(Long idUsuario){
        if (idUsuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        return movimentacaoRepository.listarGastosPorCategoria(idUsuario);
    };

}
