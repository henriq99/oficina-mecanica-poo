package com.oficina.model.servico;

import com.oficina.model.Orcavel;

/**
 * Base para os tipos de serviço que a oficina oferece. Cada subclasse decide
 * como calcular o próprio custo e quanto tempo (em horas) costuma levar -
 * isso varia bastante entre uma troca de óleo e um reparo elétrico, por
 * exemplo, então não fazia sentido colocar essa lógica aqui.
 */
public abstract class Servico implements Orcavel {

    protected static final double VALOR_HORA_MAO_DE_OBRA = 90.0;

    private final String descricao;

    protected Servico(String descricao) {
        this.descricao = descricao;
    }

    public abstract double getTempoEstimadoHoras();

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
