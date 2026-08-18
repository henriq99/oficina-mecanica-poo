package com.oficina.model.servico;

public class TrocaOleo extends Servico {

    private final TipoOleo tipoOleo;
    private final int litros;

    public TrocaOleo(TipoOleo tipoOleo, int litros) {
        super("Troca de óleo (" + tipoOleo.getNomeExibicao() + ")");
        this.tipoOleo = tipoOleo;
        this.litros = litros;
    }

    @Override
    public double calcularCusto() {
        double custoOleo = tipoOleo.getPrecoPorLitro() * litros;
        double maoDeObra = getTempoEstimadoHoras() * VALOR_HORA_MAO_DE_OBRA;
        return custoOleo + maoDeObra;
    }

    @Override
    public double getTempoEstimadoHoras() {
        return 0.5;
    }

    public enum TipoOleo {
        MINERAL(28.0, "mineral"),
        SEMISSINTETICO(42.0, "semissintético"),
        SINTETICO(65.0, "sintético");

        private final double precoPorLitro;
        private final String nomeExibicao;

        TipoOleo(double precoPorLitro, String nomeExibicao) {
            this.precoPorLitro = precoPorLitro;
            this.nomeExibicao = nomeExibicao;
        }

        public double getPrecoPorLitro() {
            return precoPorLitro;
        }

        public String getNomeExibicao() {
            return nomeExibicao;
        }
    }
}
