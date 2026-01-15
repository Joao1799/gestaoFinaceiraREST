package com.joaodev.main.Repositorio;

import com.joaodev.main.DTO.Categoria.CategoriaValorDTO;
import com.joaodev.main.DTO.Conta.ContaValorDTO;
import com.joaodev.main.Entidade.Movimentacao;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class MovimentacaoRepository implements PanacheRepository<Movimentacao> {
    @Inject
    EntityManager em;

    public BigDecimal somaGastosPorUsuario(Long idUsuario) {
        return getEntityManager()
                .createQuery(
                        """
                        select coalesce(sum(m.valor), 0)
                        from Movimentacao m
                        where m.tipoMovimentacao.id = 2
                          and m.usuario.id = :idUsuario
                        """,
                        BigDecimal.class
                )
                .setParameter("idUsuario", idUsuario)
                .getSingleResult();
    }

    public BigDecimal somaGastosPorConta(Long idConta) {
        return find(
                "select coalesce(sum(m.valor),0) " +
                        "from Movimentacao m " +
                        "where m.conta.id = ?1 " +
                        "and m.tipoMovimentacao.id = 2",
                idConta
        ).project(BigDecimal.class).firstResult();
    }

    public List<ContaValorDTO> listarGastosPorContaUsuario(Long idUsuario) {
        List<Object[]> resultados = em.createQuery(
                        "select c.nome, coalesce(sum(m.valor), :zero) " +
                                "from Movimentacao m " +
                                "join m.conta c " +
                                "where m.usuario.id = :idUsuario " +
                                "and m.tipoMovimentacao.id = 2 " +
                                "group by c.id, c.nome",
                        Object[].class
                )
                .setParameter("idUsuario", idUsuario)
                .setParameter("zero", BigDecimal.ZERO)
                .getResultList();

        return resultados.stream()
                .map(r -> new ContaValorDTO(
                        (String) r[0],
                        (BigDecimal) r[1]
                ))
                .toList();
    }

    public List<CategoriaValorDTO> listarGastosPorCategoria(Long idUsuario) {
        List<Object[]> resultados = em.createQuery(
                        "select c.nome, coalesce(sum(m.valor), :zero) " +
                                "from Movimentacao m " +
                                "join m.categoria c " +
                                "where m.usuario.id = :idUsuario " +
                                "and m.tipoMovimentacao.id = 2 " +
                                "group by c.id, c.nome",
                        Object[].class
                )
                .setParameter("idUsuario", idUsuario)
                .setParameter("zero", BigDecimal.ZERO)
                .getResultList();

        return resultados.stream()
                .map(r -> new CategoriaValorDTO(
                        (String) r[0],
                        (BigDecimal) r[1]
                ))
                .toList();
    }



    public List<Movimentacao> buscarPorMes(Long idUsuario, int mes, int ano) {

        LocalDate inicio = LocalDate.of(ano, mes, 1);
        LocalDate fim = inicio.plusMonths(1).minusDays(1);

        return find(
                "usuario.id = ?1 and data between ?2 and ?3 order by data",
                idUsuario,
                inicio,
                fim
        ).list();
    }
}
