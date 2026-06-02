package br.com.gestao.app;

import br.com.gestao.controller.MainController;
import br.com.gestao.dao.EquipeDAO;
import br.com.gestao.dao.ProjetoDAO;
import br.com.gestao.dao.UsuarioDAO;
import br.com.gestao.database.ConexaoSQLite;
import br.com.gestao.view.MainFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Erro ao iniciar a tela.");
        }

        if (!ConexaoSQLite.inicializarBanco()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Nao foi possivel iniciar o banco.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame view = new MainFrame();
            MainController controller = new MainController(
                    view,
                    new UsuarioDAO(),
                    new ProjetoDAO(),
                    new EquipeDAO()
            );
            controller.iniciar();
            view.setVisible(true);
        });
    }
}
