package com.joaodev.main.DTO.Categoria;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Builder
@Data
public class CriarCategoriaDTO {
    public String nome;
    public String icone;
    public String hashCor;
    public Long usuarioId;
}
