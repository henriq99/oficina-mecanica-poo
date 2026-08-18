package com.oficina.exception;

/** Usada quando alguém tenta fazer algo que o estado atual da ordem não permite, tipo mexer numa ordem já finalizada. */
public class OperacaoInvalidaException extends RuntimeException {

    public OperacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
