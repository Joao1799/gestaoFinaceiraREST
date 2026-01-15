package com.joaodev.main.Config;

import com.joaodev.main.Entidade.TipoMovimentacao;
import com.joaodev.main.Entidade.utils.NaturezaMovimentacao;
import com.joaodev.main.Repositorio.TipoMovimentacaoRepository;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@ApplicationScoped
public class TipoMovimentacaoInitializer {

    private final TipoMovimentacaoRepository repository;

    @Transactional
    void onStart(@Observes StartupEvent event) {

        for (NaturezaMovimentacao natureza : NaturezaMovimentacao.values()) {

            if (repository.findByNome(natureza) == null) {
                repository.persist(
                        TipoMovimentacao.builder()
                                .nome(natureza)
                                .build()
                );
            }
        }
    }
}
