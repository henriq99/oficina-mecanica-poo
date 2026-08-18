package com.oficina.model;

public class Peca implements Orcavel {

    private final String nome;
    private final double precoUnitario;
    private final int quantidade;

    public Peca(String nome, double precoUnitario, int quantidade) {
        if (precoUnitario < 0) {
            throw new IllegalArgumentException("preço da peça não pode ser negativo");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("quantidade deve ser maior que zero");
        }
        this.nome = nome;
        this.precoUnitario = precoUnitario;
        this.quantidade = quantidade;
    }

    @Override
    public double calcularCusto() {
        return precoUnitario * quantidade;
    }

    @Override
    public String getDescricao() {
        return quantidade + "x " + nome;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    /** retorna uma nova peça com a mesma unidade de preço mas outra quantidade */
    public Peca comQuantidade(int novaQuantidade) {
        return new Peca(nome, precoUnitario, novaQuantidade);
    }
}
