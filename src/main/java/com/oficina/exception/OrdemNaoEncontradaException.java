package com.oficina.exception;

public class OrdemNaoEncontradaException extends Exception {

    public OrdemNaoEncontradaException(int id) {
        super("nenhuma ordem de serviço encontrada com o id " + id);
    }
}
