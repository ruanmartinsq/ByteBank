package br.com.bytebank.controller;

import br.com.bytebank.model.Transacao;

import java.util.ArrayList;
import java.util.List;

public class TransacaoController {
    private List<Transacao> transacoes = new ArrayList<>();

    public void adicionarTransacao(Transacao transacao) {
        transacoes.add(transacao);
    }

    public List<Transacao> listarTodos() {
        return transacoes;
    }

    public Transacao listarPorId (int id) {
        for (Transacao transacao : transacoes) {
            if (transacao.getId() == id) {
                return transacao;
            }
        }
        return null;
    }

    public void atualizarTransacao (int id, Transacao transacaoNova) {
        Transacao transacaoExistente = listarPorId(id);
        if (transacaoExistente != null) {
            transacaoExistente.setTipo(transacaoNova.getTipo());
            transacaoExistente.setValor(transacaoNova.getValor());
            transacaoExistente.setDataHora(transacaoNova.getDataHora());
        } else {
            System.out.println("Transacao não encontrada.");
        }
    }

    public void excluirTransacao(int id) {
        Transacao transacaoExistente = listarPorId(id);
        if (transacaoExistente != null) {
            transacoes.remove(transacaoExistente);
        }
    }
}
