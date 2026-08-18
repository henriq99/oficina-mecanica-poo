package com.oficina.model;

/**
 * Qualquer coisa que entra numa ordem de serviço e tem um custo associado
 * (peça, mão de obra, serviço) implementa essa interface. É o que permite
 * somar o valor total da ordem sem precisar saber o tipo concreto de cada item.
 */
public interface Orcavel {

    double calcularCusto();

    String getDescricao();
}
