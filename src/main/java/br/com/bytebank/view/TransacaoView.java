package br.com.bytebank.view;

import br.com.bytebank.controller.TransacaoController;
import br.com.bytebank.model.Transacao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;

public class TransacaoView extends JFrame {
    //view nunca acessa diretamente a model
    //view pede pro controller fazer as coisas
    private TransacaoController controller = new TransacaoController();
    private String[] tipos = {"PIX", "DInheiro"};

    public TransacaoView () {
        setTitle("ByteBank");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //PAINEIS
        JPanel panelTopo = new JPanel(new BorderLayout());
        panelTopo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 5, 5));
        JPanel panelBotoes = new JPanel();

        //campos
        JTextField campoId = new JTextField();
        JTextField campoValor = new JTextField();
        JComboBox<String> comboTipo = new JComboBox<>(tipos);

        //Montando formulario
        panelFormulario.add(new JLabel("ID (Para Buscar/Deletar: "));
        panelFormulario.add(campoId);
        panelFormulario.add(new JLabel("Valor: (R$): "));
        panelFormulario.add(campoValor);
        panelFormulario.add(new JLabel("Tipo: "));
        panelFormulario.add(comboTipo);

        //botoes
        JButton botaoSalvar = new JButton("Salvar: ");
        JButton botaoBuscar = new JButton("Buscar (ID): ");
        JButton botaoEditar = new JButton("Editar: ");
        JButton botaoDeletar = new JButton("Deletar: ");

        panelBotoes.add(botaoSalvar);
        panelBotoes.add(botaoBuscar);
        panelBotoes.add(botaoEditar);
        panelBotoes.add(botaoDeletar);

        panelTopo.add(panelFormulario, BorderLayout.CENTER);
        panelTopo.add(panelBotoes, BorderLayout.SOUTH);


        add(panelTopo, BorderLayout.NORTH);

        String[]coluna  = {"ID", "Valor", "Tipo", "Data"};
        DefaultTableModel modeloTabela = new DefaultTableModel(coluna, 0);

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scrollPane  = new JScrollPane(tabela);

        add(scrollPane, BorderLayout.CENTER);

        // Açao para adicionar na table
        botaoSalvar.addActionListener((args) -> {
            int novoId = controller.listarTodos().size() + 1;
            double valor = Double.parseDouble(campoValor.getText());
            Transacao novaTransacao = new Transacao("PIX", novoId, valor, LocalDateTime.now().toString());
            controller.adicionarTransacao(novaTransacao);
            campoValor.setText("");
        });
    }
}
