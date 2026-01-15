package com.joaodev.main.DTO.Usuario;

import com.joaodev.main.Entidade.Usuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InfosUserDTO {
    public Long id;
    public String nome;
    public String email;
    public String dataCriacao;
}