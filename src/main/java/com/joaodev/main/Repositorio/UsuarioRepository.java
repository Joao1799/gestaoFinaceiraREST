package com.joaodev.main.Repositorio;

import com.joaodev.main.Entidade.Usuario;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@ApplicationScoped
public class UsuarioRepository implements PanacheRepository<Usuario> {

    public Usuario buscarPorEmail(String email){
        return find("email = ?1",email).firstResult();
    }

}
