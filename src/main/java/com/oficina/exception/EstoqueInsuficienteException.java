package com.oficina.exception;

public class EstoqueInsuficienteException extends Exception {

    public EstoqueInsuficienteException(String nomePeca, int quantidadeDisponivel, int quantidadeSolicitada) {
        super("estoque insuficiente para '" + nomePeca + "': disponível " + quantidadeDisponivel
                + ", solicitado " + quantidadeSolicitada);
    }
}
