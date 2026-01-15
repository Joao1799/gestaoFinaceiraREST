package com.joaodev.main.Entidade;

import com.joaodev.main.Entidade.utils.TipoConta;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "conta")
public class Conta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoConta tipoConta;


    @Column(name = "saldo_atual", nullable = false)
    private BigDecimal saldo;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(nullable = false, length = 50)
    private String icone;

    @Column(name = "hash_cor", nullable = false, length = 7)
    private String hashCor;

    public void aplicarMovimentacao(TipoMovimentacao tipo, BigDecimal valor) {

        if (tipo.isSaida() && saldo.compareTo(valor) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        if (tipo.isEntrada()) {
            saldo = saldo.add(valor);
        } else {
            saldo = saldo.subtract(valor);
        }
    }

}
