package br.com.bytebank.view;

import br.com.bytebank.controller.TransactionController;

public class Main {

    public static void main(String[] args) {

        TransactionController controller = new TransactionController();

        controller.registrar("PIX", 250.75);
        controller.registrar("TED", 1000);

    }
}