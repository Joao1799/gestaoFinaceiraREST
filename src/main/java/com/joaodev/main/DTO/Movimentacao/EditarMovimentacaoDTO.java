package com.joaodev.main.DTO.Movimentacao;

import com.joaodev.main.Entidade.utils.NaturezaMovimentacao;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class EditarMovimentacaoDTO {

    private String descricao;

    private LocalDate data;

    private BigDecimal valor;

    private Long contaId;

    private Long categoriaId;
}
