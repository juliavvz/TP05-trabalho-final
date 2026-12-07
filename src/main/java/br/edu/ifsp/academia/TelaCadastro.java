package br.edu.ifsp.academia;

import com.google.gson.GsonBuilder;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;

public class TelaCadastro extends JFrame {
    private final JTextField campoNome = new JTextField();
    private final JTextField campoIdade = new JTextField();
    private final JTextField campoPeso = new JTextField();
    private final JTextField campoAltura = new JTextField();
    private final JTextField campoObjetivo = new JTextField();
    private final AlunoRepository repository = new AlunoRepository();

    public TelaCadastro() {
        super("Cadastro de Aluno de Academia");
        configurarJanela();
        adicionarComponentes();
    }

    private void configurarJanela() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 390);
        setMinimumSize(new Dimension(480, 350));
        setLocationRelativeTo(null);
    }

    private void adicionarComponentes() {
        JPanel principal = new JPanel(new BorderLayout(12, 12));
        principal.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        JLabel titulo = new JLabel("Cadastro de aluno", JLabel.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        principal.add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        adicionarLinha(formulario, 0, "Nome:", campoNome);
        adicionarLinha(formulario, 1, "Idade:", campoIdade);
        adicionarLinha(formulario, 2, "Peso (kg):", campoPeso);
        adicionarLinha(formulario, 3, "Altura (m):", campoAltura);
        adicionarLinha(formulario, 4, "Objetivo:", campoObjetivo);
        principal.add(formulario, BorderLayout.CENTER);

        JButton incluir = new JButton("Incluir");
        JButton limpar = new JButton("Limpar");
        JButton apresentar = new JButton("Apresenta Dados");
        JButton sair = new JButton("Sair");

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        botoes.add(incluir);
        botoes.add(limpar);
        botoes.add(apresentar);
        botoes.add(sair);
        principal.add(botoes, BorderLayout.SOUTH);

        incluir.addActionListener(event -> incluirAluno());
        limpar.addActionListener(event -> limparCampos());
        apresentar.addActionListener(event -> apresentarDados());
        sair.addActionListener(event -> sair());

        add(principal);
        getRootPane().setDefaultButton(incluir);
    }

    private void adicionarLinha(JPanel painel, int linha, String texto, JTextField campo) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = linha;
        labelConstraints.anchor = GridBagConstraints.LINE_END;
        labelConstraints.insets = new Insets(7, 5, 7, 10);
        painel.add(new JLabel(texto), labelConstraints);

        campo.setColumns(22);
        GridBagConstraints fieldConstraints = new GridBagConstraints();
        fieldConstraints.gridx = 1;
        fieldConstraints.gridy = linha;
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.insets = new Insets(7, 5, 7, 5);
        painel.add(campo, fieldConstraints);
    }

    private Aluno lerAlunoDosCampos() {
        String nome = campoNome.getText().trim();
        String objetivo = campoObjetivo.getText().trim();
        if (nome.isEmpty() || objetivo.isEmpty()) {
            throw new IllegalArgumentException("Preencha o nome e o objetivo.");
        }

        try {
            int idade = Integer.parseInt(campoIdade.getText().trim());
            float peso = Float.parseFloat(campoPeso.getText().trim().replace(',', '.'));
            float altura = Float.parseFloat(campoAltura.getText().trim().replace(',', '.'));
            return new Aluno(nome, idade, peso, altura, objetivo);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Idade deve ser inteira; peso e altura devem ser números.");
        }
    }

    private void incluirAluno() {
        try {
            repository.inserir(lerAlunoDosCampos());
            JOptionPane.showMessageDialog(this, "Aluno incluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException | SQLException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void apresentarDados() {
        try {
            String json = new GsonBuilder().setPrettyPrinting().create().toJson(lerAlunoDosCampos());
            JOptionPane.showMessageDialog(this, json, "Dados do aluno em JSON", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limparCampos() {
        campoNome.setText("");
        campoIdade.setText("");
        campoPeso.setText("");
        campoAltura.setText("");
        campoObjetivo.setText("");
        campoNome.requestFocusInWindow();
    }

    private void sair() {
        dispose();
    }

    public void exibir() {
        setVisible(true);
    }
}
