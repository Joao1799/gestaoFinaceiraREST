package com.joaodev.main.Service;

import com.joaodev.main.DTO.Categoria.CategoriaResponseDTO;
import com.joaodev.main.DTO.Categoria.CriarCategoriaDTO;
import com.joaodev.main.Entidade.Categoria;
import com.joaodev.main.Entidade.TipoMovimentacao;
import com.joaodev.main.Entidade.Usuario;
import com.joaodev.main.Repositorio.CategoriaRepository;
import com.joaodev.main.Repositorio.TipoMovimentacaoRepository;
import com.joaodev.main.Repositorio.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

import java.util.List;

import static com.joaodev.main.Entidade.utils.NaturezaMovimentacao.SAIDA;

@AllArgsConstructor
@ApplicationScoped
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final UsuarioRepository usuarioRepository;
    private final TipoMovimentacaoRepository tipoMovimentacaoRepository;

    @Transactional
    public CategoriaResponseDTO criarCategoria(CriarCategoriaDTO dados) {
        if (dados == null) {
            throw new RuntimeException("Dados da categoria não informados");
        }

        Usuario usuario = usuarioRepository.findById(dados.usuarioId);
        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        //toda categoria é para saida, ou seja sempre cria categoria do tipo saida
        TipoMovimentacao tipo = tipoMovimentacaoRepository.findById(2L);
        if (tipo == null) {
            throw new RuntimeException("Tipo de movimentação não encontrado");
        }

        Categoria categoria = Categoria.builder()
                .nome(dados.nome)
                .usuario(usuario)
                .icone(dados.icone)
                .hashCor(dados.hashCor)
                .usuario(usuario)
                .tipoMovimentacao(tipo)
                .build();

        categoriaRepository.persist(categoria);

        return convertDTO(categoria);
    }

    public List<CategoriaResponseDTO> listarCategoriasUsuario(Long usuarioId) {
        if (usuarioId == null) {
            throw new RuntimeException("Id do usuário não informado");
        }

        List<Categoria> categorias = categoriaRepository.listarByIdUser(usuarioId);

        return categorias.stream()
                .map(this::convertDTO)
                .toList();
    }

    @Transactional
    public CategoriaResponseDTO atualizarCategoria(Long id, CategoriaResponseDTO body) {
        if (id == null) {
            throw new RuntimeException("Id da categoria não informado");
        }

        Categoria categoria = categoriaRepository.findById(id);
        if (categoria == null) {
            throw new RuntimeException("Categoria não encontrada");
        }

        if (body.getNome() != null) {
            categoria.setNome(body.getNome());
        }
        if (body.getIcone() != null) {
            categoria.setIcone(body.getIcone());
        }
        if (body.getHashCor() != null) {
            categoria.setHashCor(body.getHashCor());
        }

        categoriaRepository.persist(categoria);

        return convertDTO(categoria);
    }

    @Transactional
    public void deletarCategoria(Long id) {
        if (id == null) {
            throw new RuntimeException("Id da categoria não informado");
        }

        categoriaRepository.deleteById(id);
    }

    private CategoriaResponseDTO convertDTO(Categoria categoria) {
        return CategoriaResponseDTO.builder()
                .id(categoria.getId())
                .nome(categoria.getNome())
                .icone(categoria.getIcone())
                .hashCor(categoria.getHashCor())
                .build();
    }
}
