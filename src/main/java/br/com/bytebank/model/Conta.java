package br.com.bytebank.model;

import java.util.Objects;

public class Conta {
    private String nome;
    private String cpf;
    private Long id;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) { //como eu decido se duas contas são iguais?
        if (this == o) return true;
        if (!(o instanceof Conta conta)) return false;

        return Objects.equals(cpf, conta.cpf);
    }

    @Override
    public int hashCode() { //qual informação uso para gerar o hash da conta?
        return Objects.hash(cpf);
    }
}