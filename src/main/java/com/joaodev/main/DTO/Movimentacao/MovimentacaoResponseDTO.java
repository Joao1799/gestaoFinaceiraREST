package com.joaodev.main.DTO.Movimentacao;

import com.joaodev.main.DTO.Categoria.CategoriaResponseDTO;
import com.joaodev.main.DTO.Conta.ContaResponseDTO;
import com.joaodev.main.Entidade.Conta;
import com.joaodev.main.Entidade.utils.NaturezaMovimentacao;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;


@Builder
@Data
@AllArgsConstructor
public class MovimentacaoResponseDTO {
    private Long id;
    private String descricao;
    private LocalDate data;
    private BigDecimal valor;
    private ContaResponseDTO conta;
    private CategoriaResponseDTO categoria;
}