package com.joaodev.main.DTO.Usuario;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class CriarUsuarioDTO {
    public String nome;
    public String email;
    public String senha;
}
