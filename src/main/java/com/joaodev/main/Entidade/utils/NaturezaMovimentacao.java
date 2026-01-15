package com.joaodev.main.Entidade.utils;

import com.joaodev.main.Entidade.TipoMovimentacao;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

public enum NaturezaMovimentacao {
    ENTRADA,
    SAIDA
}