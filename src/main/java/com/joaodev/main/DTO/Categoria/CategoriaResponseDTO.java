package com.joaodev.main.DTO.Categoria;

import com.joaodev.main.Entidade.utils.NaturezaMovimentacao;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class CategoriaResponseDTO {
    public Long id;
    public String nome;
    public String icone;
    public String hashCor;
}