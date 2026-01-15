package com.joaodev.main.Service;

import com.joaodev.main.Entidade.TipoMovimentacao;
import com.joaodev.main.Entidade.utils.NaturezaMovimentacao;
import com.joaodev.main.Repositorio.TipoMovimentacaoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
@ApplicationScoped
public class TipoMovimentacaoService {

    private final TipoMovimentacaoRepository repository;

    public List<TipoMovimentacao> listar() {
        return repository.listAll();
    }
}