package com.joaodev.main.Repositorio;

import com.joaodev.main.Entidade.Categoria;
import com.joaodev.main.Entidade.Conta;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class CategoriaRepository implements PanacheRepository<Categoria> {

    public List<Categoria> listarByIdUser(Long idUser){
        return list("usuario.id", idUser);
    }

}
