package com.joaodev.main.DTO.Conta;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ValorTotalContasDTO {
    private Long idUsuario;
    private BigDecimal valorTotal;
}
