package com.joaodev.main.Repositorio;

import com.joaodev.main.Entidade.Conta;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class ContaRepository implements PanacheRepository<Conta> {

    public List<Conta> listarByIdUser(Long idUser) {
        return list("usuario.id", idUser);
    }

    public Conta pesquisaByName(String nome, Long idUser){
        return find("usuario.id = ?1 AND nome = ?2", idUser, nome).firstResult();
    }

    public BigDecimal somaSaldoByUsuario(Long idUser) {
        return find("select coalesce(sum(c.saldo), 0) from Conta c where c.usuario.id = ?1", idUser).project(BigDecimal.class).firstResult();
        //“Some todos os saldo das contas
        //que pertencem ao usuário com este id.
        //Se não existir nenhuma conta, retorne 0.”
    }
}
