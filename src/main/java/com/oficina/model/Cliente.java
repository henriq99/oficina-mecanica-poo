package com.oficina.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private final String nome;
    private final String cpf;
    private TipoCliente tipo;
    private final List<Veiculo> veiculos = new ArrayList<>();

    public Cliente(String nome, String cpf, TipoCliente tipo) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("nome do cliente não pode ser vazio");
        }
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("cpf não pode ser vazio");
        }
        this.nome = nome;
        this.cpf = cpf;
        this.tipo = tipo == null ? TipoCliente.COMUM : tipo;
    }

    public void adicionarVeiculo(Veiculo veiculo) {
        if (veiculo == null) {
            return;
        }
        veiculos.add(veiculo);
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public TipoCliente getTipo() {
        return tipo;
    }

    public void promoverParaVip() {
        this.tipo = TipoCliente.VIP;
    }

    public List<Veiculo> getVeiculos() {
        return List.copyOf(veiculos);
    }

    @Override
    public String toString() {
        return nome + " (" + cpf + ")";
    }
}
