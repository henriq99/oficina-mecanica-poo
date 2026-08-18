package com.oficina.desconto;

public class SemDesconto implements PoliticaDesconto {

    @Override
    public double aplicar(double valorBruto) {
        return valorBruto;
    }
}
