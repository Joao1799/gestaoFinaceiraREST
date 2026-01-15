package com.joaodev.main.DTO.Conta;

import com.joaodev.main.Entidade.utils.TipoConta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CriarContaDTO {
    public String nome;
    public TipoConta tipoConta;
    public BigDecimal saldo;
    public String icone;
    public String hashCor;
    public Long usuarioId;
}
