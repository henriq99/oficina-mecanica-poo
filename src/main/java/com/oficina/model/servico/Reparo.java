package com.oficina.model.servico;

/**
 * Reparo é o tipo de serviço mais "aberto": não tem uma tabela fixa de preço,
 * então quem abre a ordem informa o tempo estimado e uma taxa extra (peças
 * pequenas usadas no reparo que não valem a pena cadastrar no estoque, por
 * exemplo).
 */
public class Reparo extends Servico {

    private final double horasEstimadas;
    private final double taxaExtra;

    public Reparo(String descricao, double horasEstimadas, double taxaExtra) {
        super(descricao);
        if (horasEstimadas <= 0) {
            throw new IllegalArgumentException("tempo estimado precisa ser maior que zero");
        }
        this.horasEstimadas = horasEstimadas;
        this.taxaExtra = Math.max(taxaExtra, 0);
    }

    @Override
    public double calcularCusto() {
        return (horasEstimadas * VALOR_HORA_MAO_DE_OBRA) + taxaExtra;
    }

    @Override
    public double getTempoEstimadoHoras() {
        return horasEstimadas;
    }
}
