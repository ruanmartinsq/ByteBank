package br.com.bytebank.view;

import br.com.bytebank.controller.TransacaoController;

import javax.swing.*;

public class TransacaoView extends JFrame {
    //view nunca acessa diretamente a model
    //view pede pro controller fazer as coisas
    private TransacaoController controller = new TransacaoController();

    public TransacaoView () {
        setTitle("ByteBank");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
