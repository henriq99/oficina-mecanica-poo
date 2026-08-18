package com.oficina.estoque;

import com.oficina.exception.EstoqueInsuficienteException;
import com.oficina.model.Peca;

import java.util.HashMap;
import java.util.Map;

public class Estoque {

    // guarda só a quantidade disponível de cada peça, indexada pelo nome
    private final Map<String, Peca> disponivel = new HashMap<>();

    public void adicionar(Peca peca) {
        disponivel.merge(peca.getNome(), peca, (existente, nova) ->
                existente.comQuantidade(existente.getQuantidade() + nova.getQuantidade()));
    }

    public Peca retirar(String nomePeca, int quantidade) throws EstoqueInsuficienteException {
        Peca atual = disponivel.get(nomePeca);
        int disponivelAgora = atual == null ? 0 : atual.getQuantidade();

        if (atual == null || disponivelAgora < quantidade) {
            throw new EstoqueInsuficienteException(nomePeca, disponivelAgora, quantidade);
        }

        int restante = disponivelAgora - quantidade;
        if (restante == 0) {
            disponivel.remove(nomePeca);
        } else {
            disponivel.put(nomePeca, atual.comQuantidade(restante));
        }

        return atual.comQuantidade(quantidade);
    }

    public int quantidadeDisponivel(String nomePeca) {
        Peca peca = disponivel.get(nomePeca);
        return peca == null ? 0 : peca.getQuantidade();
    }
}
