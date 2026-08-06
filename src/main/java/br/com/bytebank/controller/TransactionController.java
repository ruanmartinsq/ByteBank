package br.com.bytebank.controller;

import br.com.bytebank.exception.ValorInvalidoException;
import br.com.bytebank.model.TransacaoDTO;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.Date;

public class TransactionController {

    public void registrar(String tipo, double valor) {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor não pode ser menor ou igual a 0!");
        }

        TransacaoDTO transacao = new TransacaoDTO(tipo, valor, LocalDateTime.now().toString());

        Path caminho = Path.of("historico.txt");
        try {
            Files.writeString(caminho, transacao + System.lineSeparator(), StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gravar");
        }
    }
}
