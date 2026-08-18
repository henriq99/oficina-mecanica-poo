package com.oficina;

import com.oficina.estoque.Estoque;
import com.oficina.exception.OrdemNaoEncontradaException;
import com.oficina.model.Cliente;
import com.oficina.model.Veiculo;
import com.oficina.ordem.OrdemServico;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Ponto central que junta clientes, estoque e ordens de serviço. É a classe
 * que o Main usa pra não precisar conhecer os detalhes internos de cada
 * módulo.
 */
public class Oficina {

    private final String nome;
    private final List<Cliente> clientes = new ArrayList<>();
    private final Map<Integer, OrdemServico> ordens = new LinkedHashMap<>();
    private final Estoque estoque = new Estoque();
    private int proximoId = 1;

    public Oficina(String nome) {
        this.nome = nome;
    }

    public void cadastrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public OrdemServico abrirOrdem(Cliente cliente, Veiculo veiculo) {
        OrdemServico ordem = new OrdemServico(proximoId++, cliente, veiculo);
        ordens.put(ordem.getId(), ordem);
        return ordem;
    }

    public OrdemServico buscarOrdem(int id) throws OrdemNaoEncontradaException {
        OrdemServico ordem = ordens.get(id);
        if (ordem == null) {
            throw new OrdemNaoEncontradaException(id);
        }
        return ordem;
    }

    public Estoque getEstoque() {
        return estoque;
    }

    public List<Cliente> getClientes() {
        return List.copyOf(clientes);
    }

    public List<OrdemServico> getOrdens() {
        return List.copyOf(ordens.values());
    }

    public String getNome() {
        return nome;
    }
}
