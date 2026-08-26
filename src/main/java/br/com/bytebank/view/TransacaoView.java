package br.com.bytebank.view;

import br.com.bytebank.controller.TransacaoController;
import br.com.bytebank.model.Transacao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
//https://jdatepicker.github.io/
//adicionar TransacaoTipo e o campo de data

public class TransacaoView extends JFrame {
    //view nunca acessa diretamente a model
    //view pede pro controller fazer as coisas
    private TransacaoController controller = new TransacaoController();
    private String[] tipos = {"PIX", "DInheiro"};

    public TransacaoView() {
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

        String[] coluna = {"ID", "Valor", "Tipo", "Data"};
        DefaultTableModel modeloTabela = new DefaultTableModel(coluna, 0);

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        add(scrollPane, BorderLayout.CENTER);

        // Açao para adicionar na table
        botaoSalvar.addActionListener((args) -> {
            if (campoValor.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, preencha o campo VALOR para salvar!");
                return;
            }

            try {
                int novoId = controller.listarTodos().size() + 1;
                double valor = Double.parseDouble(campoValor.getText());
                String tipo = (String) comboTipo.getSelectedItem();
                Transacao novaTransacao = new Transacao(tipo, novoId, valor, LocalDateTime.now().toString());

                controller.adicionarTransacao(novaTransacao);
                atualizarTabela(modeloTabela);
                limparCampos(campoId, campoValor);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Não foi possível salvar a transação!");
            }
        });

        botaoBuscar.addActionListener((args) -> {
            try {
                int idBusca = Integer.parseInt(campoId.getText());
                Transacao t = controller.listarPorId(idBusca);

                if (t != null) {
                    campoValor.setText(String.valueOf(t.getValor()));
                    comboTipo.setSelectedItem(t.getTipo());
                } else {
                    JOptionPane.showMessageDialog(this, "Transacao não encontrada");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Digite um ID válido.");
            }
        });

        botaoEditar.addActionListener((args) -> {
            try {
                int idBusca = Integer.parseInt(campoId.getText());
                double valor = Double.parseDouble((campoValor.getText()));
                String tipo = (String) comboTipo.getSelectedItem();

                Transacao transacaoAtualizada = new Transacao(tipo, idBusca, valor, LocalDateTime.now().toString());
                controller.atualizarTransacao(idBusca, transacaoAtualizada);
                atualizarTabela(modeloTabela);
                limparCampos(campoId, campoValor);
                JOptionPane.showMessageDialog(this, "Transacao atualizada com sucesso!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao editar. Busque um ID válido primeiro");
            }
        });

        botaoDeletar.addActionListener((args -> {
            try {
                int idBusca = Integer.parseInt(campoId.getText());
                Transacao t = controller.listarPorId(idBusca);
                if (t != null) {
                    controller.excluirTransacao(idBusca);
                } else {
                    JOptionPane.showMessageDialog(this, "ID não existe!");
                }
                atualizarTabela(modeloTabela);
                limparCampos(campoId, campoValor);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Digite um ID válido para deletar.");
            }
        }));
    }

    private void atualizarTabela(DefaultTableModel modeloTabela) {
        modeloTabela.setRowCount(0);
        for (Transacao t : controller.listarTodos()) {
            modeloTabela.addRow(new Object[]{t.getId(), t.getValor(), t.getTipo(), t.getDataHora()});
        }
    }

    private void limparCampos(JTextField id, JTextField valor) {
        id.setText("");
        valor.setText("");
    }


}
