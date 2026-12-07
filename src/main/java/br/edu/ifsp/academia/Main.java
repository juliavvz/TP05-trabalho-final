package br.edu.ifsp.academia;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        try {
            Database.inicializar();
            SwingUtilities.invokeLater(() -> new TelaCadastro().exibir());
        } catch (Exception exception) {
            JOptionPane.showMessageDialog(
                    null,
                    "Não foi possível inicializar o banco de dados:\n" + exception.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
