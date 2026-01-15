package com.joaodev.main.DTO.Conta;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Builder
@Data
public class ContaValorDTO {
    public String nomeConta;
    public BigDecimal valor;

    public ContaValorDTO(String nomeConta, BigDecimal valor) {
        this.nomeConta = nomeConta;
        this.valor = valor;
    }
}