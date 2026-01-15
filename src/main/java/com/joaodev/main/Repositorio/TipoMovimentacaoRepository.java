package com.joaodev.main.Repositorio;

import com.joaodev.main.Entidade.TipoMovimentacao;
import com.joaodev.main.Entidade.utils.NaturezaMovimentacao;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TipoMovimentacaoRepository implements PanacheRepository<TipoMovimentacao> {

    public TipoMovimentacao findByNome(NaturezaMovimentacao nome) {
        return find("nome", nome).firstResult();
    }
}