package br.com.bytebank.model;

public class Transacao {
    private TransacaoTipo tipo;
    private int id;
    private double valor;
    private String dataHora;

    public Transacao(TransacaoTipo tipo, int id, double valor, String dataHora) {
        this.tipo = tipo;
        this.id = id;
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public TransacaoTipo getTipo() {
        return tipo;
    }

    public void setTipo(TransacaoTipo tipo) {
        this.tipo = tipo;
    }

    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
