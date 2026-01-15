package com.joaodev.main.Entidade;

import com.joaodev.main.Entidade.utils.NaturezaMovimentacao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tipo_movimentacao")
public class TipoMovimentacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private NaturezaMovimentacao nome;


    public boolean isEntrada() {
        return this.nome == NaturezaMovimentacao.ENTRADA;
    }

    public boolean isSaida() {
        return this.nome == NaturezaMovimentacao.SAIDA;
    }
}
