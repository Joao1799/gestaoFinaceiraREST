package com.joaodev.main.Service;

import com.joaodev.main.DTO.Conta.ContaResponseDTO;
import com.joaodev.main.DTO.Conta.CriarContaDTO;
import com.joaodev.main.DTO.Conta.ValorTotalContasDTO;
import com.joaodev.main.DTO.Usuario.InfosUserDTO;
import com.joaodev.main.Entidade.Conta;
import com.joaodev.main.Entidade.Movimentacao;
import com.joaodev.main.Entidade.Usuario;
import com.joaodev.main.HashSenha.SenhaUtils;
import com.joaodev.main.Repositorio.ContaRepository;
import com.joaodev.main.Repositorio.MovimentacaoRepository;
import com.joaodev.main.Repositorio.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@AllArgsConstructor
@ApplicationScoped
public class ContaService {

    private final ContaRepository contaRepository;
    private final UsuarioRepository usuarioRepository;
    private final MovimentacaoRepository movimentacaoRepository;


    @Transactional
    public ContaResponseDTO criarConta(CriarContaDTO dados) {

        if (dados == null) {
            throw new IllegalArgumentException("Informações da conta não foram enviadas");
        }

        if (dados.nome == null || dados.nome.isBlank()) {
            throw new RuntimeException("Nome da conta é obrigatório");
        }

        if (dados.tipoConta == null) {
            throw new RuntimeException("Tipo da conta é obrigatório");
        }

        if (dados.saldo == null) {
            throw new RuntimeException("Saldo é obrigatório");
        }

        if (dados.icone == null) {
            throw new RuntimeException("Icone é obrigatório");
        }

        if (dados.hashCor == null) {
            throw new RuntimeException("Cor é obrigatório");
        }

        if (dados.saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Saldo não pode ser negativo");
        }

        Usuario infosUser = usuarioRepository.findById(dados.usuarioId);

        if (infosUser == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        Conta infosContaExistente = contaRepository.pesquisaByName(dados.getNome(), infosUser.getId());

        if (infosContaExistente != null) {
            throw new RuntimeException("Nome de conta já cadastrado para este usuário");
        }

        Conta novaConta = Conta.builder()
                .nome(dados.nome)
                .tipoConta(dados.tipoConta)
                .saldo(dados.saldo)
                .icone(dados.icone)
                .hashCor(dados.hashCor)
                .usuario(infosUser)
                .build();

        contaRepository.persist(novaConta);

        return ContaResponseDTO.builder()
                .id(novaConta.getId())
                .nome(novaConta.getNome())
                .tipoConta(novaConta.getTipoConta())
                .icone(novaConta.getIcone())
                .hashCor(novaConta.getHashCor())
                .saldo(novaConta.getSaldo())
                .idUsuario(infosUser.getId())
                .build();
    }


    public List<ContaResponseDTO> listarConstaUser(Long idUser) {
        if (idUser == null) {
            throw new RuntimeException("Usuario não encontrado");
        }

        List<Conta> listaContaUser = contaRepository.listarByIdUser(idUser);

        return listaContaUser.stream()
                .map(conta -> ContaResponseDTO.builder()
                        .id(conta.getId())
                        .nome(conta.getNome())
                        .tipoConta(conta.getTipoConta())
                        .saldo(conta.getSaldo())
                        .icone(conta.getIcone())
                        .hashCor(conta.getHashCor())
                        .idUsuario(conta.getUsuario().getId())
                        .build()
                )
                .toList();
    }

    public BigDecimal valorTotalContas(Long idUser) {
        if (idUser == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        return contaRepository.somaSaldoByUsuario(idUser);
    }


    @Transactional
    public ContaResponseDTO editarConta(Long idConta, ContaResponseDTO body) {
        if (idConta == null) {
            throw new RuntimeException("Id da conta não informado");
        }

        Conta infosConta = contaRepository.findById(idConta);

        BigDecimal valorGastosUsuario = movimentacaoRepository.somaGastosPorConta(idConta);


        if (infosConta == null) {
            throw new RuntimeException("Conta não encontrada");
        }

        if (body.getNome() != null) {
            infosConta.setNome(body.getNome());
        }

        if (body.getTipoConta() != null) {
            infosConta.setTipoConta(body.getTipoConta());
        }

        if (body.getIcone() != null) {
            infosConta.setIcone(body.getIcone());
        }

        if (body.getHashCor() != null) {
            infosConta.setHashCor(body.getHashCor());
        }

        if (body.getSaldo() != null) {
            BigDecimal totalGastos = valorGastosUsuario != null
                    ? valorGastosUsuario
                    : BigDecimal.ZERO;

            infosConta.setSaldo(
                    body.getSaldo().subtract(totalGastos)
            );
        }


        if (body.getIdUsuario() != null) {
            Usuario usuario = usuarioRepository.findById(body.getIdUsuario() );
            if (usuario == null) {
                throw new RuntimeException("Usuário não encontrado");
            }
            infosConta.setUsuario(usuario);
        }

        contaRepository.persist(infosConta);

        return ContaResponseDTO.builder()
                .id(infosConta.getId())
                .nome(infosConta.getNome())
                .tipoConta(infosConta.getTipoConta())
                .hashCor(infosConta.getHashCor())
                .icone(infosConta.getIcone())
                .saldo(infosConta.getSaldo())
                .idUsuario(infosConta.getUsuario().getId())
                .build();
    }

    @Transactional
    public void deleteConta(Long idConta){
        if (idConta == null) {
            throw new RuntimeException("Id da conta não informado");
        }

        contaRepository.deleteById(idConta);
    }


}
