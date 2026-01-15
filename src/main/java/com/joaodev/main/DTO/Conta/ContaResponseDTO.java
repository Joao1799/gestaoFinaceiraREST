package com.joaodev.main.DTO.Conta;

import com.joaodev.main.DTO.Usuario.InfosUserDTO;
import com.joaodev.main.Entidade.Conta;
import com.joaodev.main.Entidade.Usuario;
import com.joaodev.main.Entidade.utils.TipoConta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ContaResponseDTO {
    public Long id;
    public String nome;
    public TipoConta tipoConta;
    public String icone;
    public String hashCor;
    public BigDecimal saldo;
    public Long idUsuario;
}