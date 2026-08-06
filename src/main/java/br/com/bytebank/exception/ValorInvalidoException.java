package br.com.bytebank.exception;

import br.com.bytebank.controller.TransactionController;
import br.com.bytebank.model.TransacaoDTO;

public class ValorInvalidoException extends RuntimeException {
    public ValorInvalidoException(String message) {
        super(message);
    }
}
