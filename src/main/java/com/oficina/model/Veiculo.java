package com.oficina.model;

import java.util.Objects;

public class Veiculo {

    private final String placa;
    private final String modelo;
    private final int ano;
    private int quilometragem;

    public Veiculo(String placa, String modelo, int ano, int quilometragem) {
        this.placa = placa.toUpperCase();
        this.modelo = modelo;
        this.ano = ano;
        this.quilometragem = Math.max(quilometragem, 0);
    }

    public void registrarQuilometragem(int novaQuilometragem) {
        if (novaQuilometragem < quilometragem) {
            throw new IllegalArgumentException(
                    "quilometragem informada é menor que a registrada anteriormente");
        }
        quilometragem = novaQuilometragem;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public int getQuilometragem() {
        return quilometragem;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Veiculo veiculo)) return false;
        return placa.equals(veiculo.placa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(placa);
    }

    @Override
    public String toString() {
        return modelo + " (" + placa + ", " + ano + ")";
    }
}
