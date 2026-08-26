package br.com.bytebank.controller;

import br.com.bytebank.model.Conta;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ContaController {
    private Set<Conta> contas = new HashSet<>();
    private Map<String, Conta> contasPorCpf = new HashMap<>();

    //add
    public void adicionarConta(Conta conta) {
        contas.add(conta);
        contasPorCpf.put(conta.getCpf(), conta);
    }

    public Set<Conta> listarTodos() {
        return contas;
    }

    //byId
    public Conta listarPorId(Long id) {
        for (Conta conta : contas) {
            if (conta.getId().equals(id)) {
                return conta;
            }
        }
        return null;
    }

    //byCPF
    public Conta listarPorCpf(String cpf) {
        return contasPorCpf.get(cpf);
    }

    //update
    public void atualizarConta(Long id, Conta contaNova) {
        Conta contaExistente = listarPorId(id);
        if (contaExistente != null) {
            //por cpf antigo
            contasPorCpf.remove(contaExistente.getCpf());

            //novos dados
            contaExistente.setNome(contaNova.getNome());
            contaExistente.setCpf(contaNova.getCpf());

            //add com cpfnovo
            contasPorCpf.put(contaExistente.getCpf(), contaExistente);
        } else {
            System.out.println("Conta não encontrada.");
        }
    }

    //deleteById
    public void excluirConta(Long id) {
        Conta contaExistente = listarPorId(id);
        if (contaExistente != null) {
            contas.remove(contaExistente);
            contasPorCpf.remove(contaExistente.getCpf());
        } else {
            System.out.println("Conta não encontrada.");
        }
    }
}