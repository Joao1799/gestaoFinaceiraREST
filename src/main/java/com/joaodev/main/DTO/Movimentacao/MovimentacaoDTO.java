package com.joaodev.main.DTO.Movimentacao;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
public class MovimentacaoDTO {
    private String descricao;
    private LocalDate data;
    private BigDecimal valor;
    private Long usuarioId;
    private Long contaId;
    private Long categoriaId;
}
