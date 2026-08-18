package com.oficina.model.servico;

public class Revisao extends Servico {

    private final int nivel; // 1 = básica, 2 = completa, 3 = geral

    public Revisao(int nivel) {
        super("Revisão " + nomeDoNivel(nivel));
        if (nivel < 1 || nivel > 3) {
            throw new IllegalArgumentException("nível de revisão deve ser 1, 2 ou 3");
        }
        this.nivel = nivel;
    }

    private static String nomeDoNivel(int nivel) {
        return switch (nivel) {
            case 1 -> "básica";
            case 2 -> "completa";
            case 3 -> "geral";
            default -> "desconhecida";
        };
    }

    @Override
    public double calcularCusto() {
        return getTempoEstimadoHoras() * VALOR_HORA_MAO_DE_OBRA;
    }

    @Override
    public double getTempoEstimadoHoras() {
        return switch (nivel) {
            case 1 -> 1.0;
            case 2 -> 2.5;
            case 3 -> 4.0;
            default -> 0.0;
        };
    }
}
