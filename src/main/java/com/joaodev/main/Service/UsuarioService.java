package com.joaodev.main.Service;

import com.joaodev.main.DTO.Usuario.CriarUsuarioDTO;
import com.joaodev.main.DTO.Usuario.InfosUserDTO;
import com.joaodev.main.DTO.Usuario.LoginUsuarioDTO;
import com.joaodev.main.Entidade.Usuario;
import com.joaodev.main.HashSenha.SenhaUtils;
import com.joaodev.main.Repositorio.UsuarioRepository;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@ApplicationScoped
public class UsuarioService {

    final UsuarioRepository usuarioRepository;

    @Transactional
    public Usuario AddUsuario(CriarUsuarioDTO dados){
        if(dados == null){
            throw new RuntimeException("Não poder enviar campos nulos");
        }

        Usuario existente = usuarioRepository.buscarPorEmail(dados.email);
        if (existente != null) {
            throw new RuntimeException("Já existe um usuário cadastrado com este email");
        }

        Usuario userEntidade = Usuario.builder()
                .nome(dados.nome)
                .email(dados.email)
                .senha(SenhaUtils.hash(dados.senha))
                .dataCriacao(LocalDateTime.now())
                .build();

        usuarioRepository.persist(userEntidade);
        return userEntidade;
    };

    public InfosUserDTO BuscarUsuario(Long idUser){
        if(idUser == null){
            throw new RuntimeException("Usuario não encontrado");
        }

        Usuario usuario = usuarioRepository.findById(idUser);

        if (usuario == null) {
            throw new RuntimeException("Usuário ou senha inválidos");
        }

        return InfosUserDTO.builder()
                .id(usuario.getId())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .dataCriacao(String.valueOf(usuario.getDataCriacao()))
                .build();
    }


    public String login(LoginUsuarioDTO dto) {
        Usuario usuario = usuarioRepository.buscarPorEmail(dto.email);

        if (usuario == null) {
            throw new RuntimeException("Usuário ou senha inválidos");
        }

        boolean senhaValida = SenhaUtils.verificar(
                dto.senha,
                usuario.getSenha()
        );

        if (!senhaValida) {
            throw new RuntimeException("Usuário ou senha inválidos");
        }
        return gerarToken(usuario);
    }

    private String gerarToken(Usuario usuario) {
        return Jwt.issuer("gestor-financeiro")
                .upn(usuario.getEmail())
                .claim("id", usuario.getId())
                .claim("nome", usuario.getNome())
                .expiresIn(3600)
                .sign();
    }

    @Transactional
    public InfosUserDTO EditarUsuario(Long idUser, CriarUsuarioDTO dados){

        if (dados == null) {
            throw new IllegalArgumentException("Dados do usuário são obrigatórios");
        }

        Usuario usuario = usuarioRepository.findById(idUser);

        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        if (dados.nome != null) {
            usuario.setNome(dados.nome);
        }

        if (dados.email != null) {
            usuario.setEmail(dados.email);
        }

        if (dados.senha != null && !dados.senha.isBlank()) {
            usuario.setSenha(SenhaUtils.hash(dados.senha));
        }

        return InfosUserDTO.builder()
                .id(usuario.getId())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .dataCriacao(String.valueOf(usuario.getDataCriacao()))
                .build();
    }


}
