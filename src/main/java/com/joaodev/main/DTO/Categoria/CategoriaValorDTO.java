package com.joaodev.main.DTO.Categoria;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;


@Builder
@Data
public class CategoriaValorDTO {
    public String nomeCategoria;
    public BigDecimal valor;

    public CategoriaValorDTO(String nomeConta, BigDecimal valor) {
        this.nomeCategoria = nomeConta;
        this.valor = valor;
    }
}
