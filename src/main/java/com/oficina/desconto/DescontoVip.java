package com.oficina.desconto;

public class DescontoVip implements PoliticaDesconto {

    private static final double PERCENTUAL = 0.10;

    @Override
    public double aplicar(double valorBruto) {
        return valorBruto * (1 - PERCENTUAL);
    }
}
