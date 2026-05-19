package br.com.gestao.view;

import br.com.gestao.model.Equipe;
import br.com.gestao.model.Projeto;
import br.com.gestao.model.Usuario;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private static final String[] PERFIS_USUARIO = {"Administrador", "Gerente", "Colaborador"};
    private static final String[] STATUS_PROJETO = {"Planejado", "Em andamento", "Concluido", "Cancelado"};

    private final JTextField nomeUsuarioField;
    private final JTextField cpfUsuarioField;
    private final JComboBox<String> perfilUsuarioCombo;
    private final JButton salvarUsuarioButton;
    private final JButton limparUsuarioButton;
    private final JButton atualizarUsuarioButton;
    private final DefaultTableModel usuariosTableModel;

    private final JTextField nomeProjetoField;
    private final JTextArea descricaoProjetoArea;
    private final JTextField dataInicioProjetoField;
    private final JTextField dataTerminoProjetoField;
    private final JComboBox<String> statusProjetoCombo;
    private final JComboBox<Usuario> gerenteProjetoCombo;
    private final JButton salvarProjetoButton;
    private final JButton limparProjetoButton;
    private final JButton atualizarProjetoButton;
    private final DefaultTableModel projetosTableModel;

    private final JTextField nomeEquipeField;
    private final JTextArea descricaoEquipeArea;
    private final JList<Usuario> membrosEquipeList;
    private final JList<Projeto> projetosEquipeList;
    private final DefaultListModel<Usuario> membrosEquipeModel;
    private final DefaultListModel<Projeto> projetosEquipeModel;
    private final JButton salvarEquipeButton;
    private final JButton limparEquipeButton;
    private final JButton atualizarEquipeButton;
    private final DefaultTableModel equipesTableModel;

    public MainFrame() {
        nomeUsuarioField = new JTextField(20);
        cpfUsuarioField = new JTextField(14);
        perfilUsuarioCombo = new JComboBox<>(PERFIS_USUARIO);
        salvarUsuarioButton = new JButton("Salvar");
        limparUsuarioButton = new JButton("Limpar");
        atualizarUsuarioButton = new JButton("Atualizar");
        usuariosTableModel = criarTableModel(new Object[]{"Nome", "CPF", "Perfil"});

        nomeProjetoField = new JTextField(20);
        descricaoProjetoArea = criarTextArea();
        dataInicioProjetoField = new JTextField(12);
        dataTerminoProjetoField = new JTextField(12);
        statusProjetoCombo = new JComboBox<>(STATUS_PROJETO);
        gerenteProjetoCombo = new JComboBox<>();
        salvarProjetoButton = new JButton("Salvar");
        limparProjetoButton = new JButton("Limpar");
        atualizarProjetoButton = new JButton("Atualizar");
        projetosTableModel = criarTableModel(new Object[]{
                "Nome",
                "Descricao",
                "Inicio",
                "Termino",
                "Status",
                "Gerente"
        });

        nomeEquipeField = new JTextField(20);
        descricaoEquipeArea = criarTextArea();
        membrosEquipeModel = new DefaultListModel<>();
        projetosEquipeModel = new DefaultListModel<>();
        membrosEquipeList = new JList<>(membrosEquipeModel);
        projetosEquipeList = new JList<>(projetosEquipeModel);
        membrosEquipeList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        projetosEquipeList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        salvarEquipeButton = new JButton("Salvar");
        limparEquipeButton = new JButton("Limpar");
        atualizarEquipeButton = new JButton("Atualizar");
        equipesTableModel = criarTableModel(new Object[]{"Nome", "Descricao", "Membros", "Projetos"});

        setTitle("Gestao de usuarios, projetos e equipes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1150, 680);
        setMinimumSize(new Dimension(980, 620));
        setLocationRelativeTo(null);
        add(criarTela());
    }

    public String getNomeUsuarioInformado() {
        return nomeUsuarioField.getText();
    }

    public String getCpfUsuarioInformado() {
        return cpfUsuarioField.getText();
    }

    public String getPerfilUsuarioInformado() {
        return String.valueOf(perfilUsuarioCombo.getSelectedItem());
    }

    public String getNomeProjetoInformado() {
        return nomeProjetoField.getText();
    }

    public String getDescricaoProjetoInformada() {
        return descricaoProjetoArea.getText();
    }

    public String getDataInicioProjetoInformada() {
        return dataInicioProjetoField.getText();
    }

    public String getDataTerminoProjetoInformada() {
        return dataTerminoProjetoField.getText();
    }

    public String getStatusProjetoInformado() {
        return String.valueOf(statusProjetoCombo.getSelectedItem());
    }

    public Usuario getGerenteSelecionado() {
        return (Usuario) gerenteProjetoCombo.getSelectedItem();
    }

    public String getNomeEquipeInformado() {
        return nomeEquipeField.getText();
    }

    public String getDescricaoEquipeInformada() {
        return descricaoEquipeArea.getText();
    }

    public List<Usuario> getMembrosSelecionadosEquipe() {
        return new ArrayList<>(membrosEquipeList.getSelectedValuesList());
    }

    public List<Projeto> getProjetosSelecionadosEquipe() {
        return new ArrayList<>(projetosEquipeList.getSelectedValuesList());
    }

    public void adicionarAcaoSalvarUsuario(java.awt.event.ActionListener listener) {
        salvarUsuarioButton.addActionListener(listener);
    }

    public void adicionarAcaoLimparUsuario(java.awt.event.ActionListener listener) {
        limparUsuarioButton.addActionListener(listener);
    }

    public void adicionarAcaoAtualizarUsuario(java.awt.event.ActionListener listener) {
        atualizarUsuarioButton.addActionListener(listener);
    }

    public void adicionarAcaoSalvarProjeto(java.awt.event.ActionListener listener) {
        salvarProjetoButton.addActionListener(listener);
    }

    public void adicionarAcaoLimparProjeto(java.awt.event.ActionListener listener) {
        limparProjetoButton.addActionListener(listener);
    }

    public void adicionarAcaoAtualizarProjeto(java.awt.event.ActionListener listener) {
        atualizarProjetoButton.addActionListener(listener);
    }

    public void adicionarAcaoSalvarEquipe(java.awt.event.ActionListener listener) {
        salvarEquipeButton.addActionListener(listener);
    }

    public void adicionarAcaoLimparEquipe(java.awt.event.ActionListener listener) {
        limparEquipeButton.addActionListener(listener);
    }

    public void adicionarAcaoAtualizarEquipe(java.awt.event.ActionListener listener) {
        atualizarEquipeButton.addActionListener(listener);
    }

    public void atualizarTabelaUsuarios(List<Usuario> usuarios) {
        usuariosTableModel.setRowCount(0);
        for (Usuario usuario : usuarios) {
            usuariosTableModel.addRow(new Object[]{
                    usuario.getNome(),
                    usuario.getCpf(),
                    usuario.getPerfil()
            });
        }
    }

    public void atualizarTabelaProjetos(List<Projeto> projetos) {
        projetosTableModel.setRowCount(0);
        for (Projeto projeto : projetos) {
            projetosTableModel.addRow(new Object[]{
                    projeto.getNome(),
                    projeto.getDescricao(),
                    projeto.getDataInicio(),
                    projeto.getDataTerminoPrevista(),
                    projeto.getStatus(),
                    projeto.getGerenteNome()
            });
        }
    }

    public void atualizarTabelaEquipes(List<Equipe> equipes) {
        equipesTableModel.setRowCount(0);
        for (Equipe equipe : equipes) {
            equipesTableModel.addRow(new Object[]{
                    equipe.getNome(),
                    equipe.getDescricao(),
                    equipe.getResumoMembros(),
                    equipe.getResumoProjetos()
            });
        }
    }

    public void atualizarGerentesDisponiveis(List<Usuario> gerentes) {
        DefaultComboBoxModel<Usuario> model = new DefaultComboBoxModel<>();
        for (Usuario gerente : gerentes) {
            model.addElement(gerente);
        }
        gerenteProjetoCombo.setModel(model);
        gerenteProjetoCombo.setSelectedIndex(model.getSize() > 0 ? 0 : -1);
    }

    public void atualizarMembrosDisponiveis(List<Usuario> usuarios) {
        membrosEquipeModel.clear();
        for (Usuario usuario : usuarios) {
            membrosEquipeModel.addElement(usuario);
        }
    }

    public void atualizarProjetosDisponiveis(List<Projeto> projetos) {
        projetosEquipeModel.clear();
        for (Projeto projeto : projetos) {
            projetosEquipeModel.addElement(projeto);
        }
    }

    public void limparFormularioUsuario() {
        nomeUsuarioField.setText("");
        cpfUsuarioField.setText("");
        perfilUsuarioCombo.setSelectedIndex(0);
        nomeUsuarioField.requestFocusInWindow();
    }

    public void limparFormularioProjeto() {
        nomeProjetoField.setText("");
        descricaoProjetoArea.setText("");
        dataInicioProjetoField.setText("");
        dataTerminoProjetoField.setText("");
        statusProjetoCombo.setSelectedIndex(0);
        if (gerenteProjetoCombo.getItemCount() > 0) {
            gerenteProjetoCombo.setSelectedIndex(0);
        }
        nomeProjetoField.requestFocusInWindow();
    }

    public void limparFormularioEquipe() {
        nomeEquipeField.setText("");
        descricaoEquipeArea.setText("");
        membrosEquipeList.clearSelection();
        projetosEquipeList.clearSelection();
        nomeEquipeField.requestFocusInWindow();
    }

    public void mostrarInformacao(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarAviso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    public void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private JPanel criarTela() {
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        painelPrincipal.add(criarCabecalho(), BorderLayout.NORTH);
        painelPrincipal.add(criarAbas(), BorderLayout.CENTER);
        return painelPrincipal;
    }

    private JPanel criarCabecalho() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.add(new JLabel("Sistema de cadastro de usuarios, projetos e equipes"), BorderLayout.NORTH);
        painel.add(new JLabel("Projetos com gerente responsavel e equipes vinculadas a multiplos projetos"), BorderLayout.SOUTH);
        return painel;
    }

    private JTabbedPane criarAbas() {
        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Usuarios", criarAbaUsuarios());
        abas.addTab("Projetos", criarAbaProjetos());
        abas.addTab("Equipes", criarAbaEquipes());
        return abas;
    }

    private JPanel criarAbaUsuarios() {
        JPanel painel = new JPanel(new BorderLayout(15, 0));
        painel.add(criarFormularioUsuario(), BorderLayout.WEST);
        painel.add(criarTabela(usuariosTableModel, "Usuarios cadastrados"), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarAbaProjetos() {
        JPanel painel = new JPanel(new BorderLayout(15, 0));
        painel.add(criarFormularioProjeto(), BorderLayout.WEST);
        painel.add(criarTabela(projetosTableModel, "Projetos cadastrados"), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarAbaEquipes() {
        JPanel painel = new JPanel(new BorderLayout(15, 0));
        painel.add(criarFormularioEquipe(), BorderLayout.WEST);
        painel.add(criarTabela(equipesTableModel, "Equipes cadastradas"), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarFormularioUsuario() {
        JPanel painel = criarPainelFormulario("Novo usuario", 320);
        GridBagConstraints gbc = criarGridBagConstraints();

        painel.add(new JLabel("Nome completo:"), gbc);
        gbc.gridy++;
        painel.add(nomeUsuarioField, gbc);

        gbc.gridy++;
        painel.add(new JLabel("CPF:"), gbc);
        gbc.gridy++;
        painel.add(cpfUsuarioField, gbc);

        gbc.gridy++;
        painel.add(new JLabel("Perfil:"), gbc);
        gbc.gridy++;
        painel.add(perfilUsuarioCombo, gbc);

        gbc.gridy++;
        painel.add(criarBotoes(salvarUsuarioButton, limparUsuarioButton, atualizarUsuarioButton), gbc);
        return painel;
    }

    private JPanel criarFormularioProjeto() {
        JPanel painel = criarPainelFormulario("Novo projeto", 360);
        GridBagConstraints gbc = criarGridBagConstraints();

        painel.add(new JLabel("Nome do projeto:"), gbc);
        gbc.gridy++;
        painel.add(nomeProjetoField, gbc);

        gbc.gridy++;
        painel.add(new JLabel("Descricao:"), gbc);
        gbc.gridy++;
        painel.add(criarScrollTexto(descricaoProjetoArea, 110), gbc);

        gbc.gridy++;
        painel.add(new JLabel("Data de inicio (AAAA-MM-DD):"), gbc);
        gbc.gridy++;
        painel.add(dataInicioProjetoField, gbc);

        gbc.gridy++;
        painel.add(new JLabel("Data de termino prevista (AAAA-MM-DD):"), gbc);
        gbc.gridy++;
        painel.add(dataTerminoProjetoField, gbc);

        gbc.gridy++;
        painel.add(new JLabel("Status:"), gbc);
        gbc.gridy++;
        painel.add(statusProjetoCombo, gbc);

        gbc.gridy++;
        painel.add(new JLabel("Gerente responsavel:"), gbc);
        gbc.gridy++;
        painel.add(gerenteProjetoCombo, gbc);

        gbc.gridy++;
        painel.add(criarBotoes(salvarProjetoButton, limparProjetoButton, atualizarProjetoButton), gbc);
        return painel;
    }

    private JPanel criarFormularioEquipe() {
        JPanel painel = criarPainelFormulario("Nova equipe", 380);
        GridBagConstraints gbc = criarGridBagConstraints();

        painel.add(new JLabel("Nome da equipe:"), gbc);
        gbc.gridy++;
        painel.add(nomeEquipeField, gbc);

        gbc.gridy++;
        painel.add(new JLabel("Descricao:"), gbc);
        gbc.gridy++;
        painel.add(criarScrollTexto(descricaoEquipeArea, 90), gbc);

        gbc.gridy++;
        painel.add(new JLabel("Membros vinculados:"), gbc);
        gbc.gridy++;
        painel.add(criarScrollLista(membrosEquipeList, 120), gbc);

        gbc.gridy++;
        painel.add(new JLabel("Projetos vinculados:"), gbc);
        gbc.gridy++;
        painel.add(criarScrollLista(projetosEquipeList, 120), gbc);

        gbc.gridy++;
        painel.add(criarBotoes(salvarEquipeButton, limparEquipeButton, atualizarEquipeButton), gbc);
        return painel;
    }

    private JPanel criarPainelFormulario(String titulo, int largura) {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(BorderFactory.createTitledBorder(titulo));
        painel.setPreferredSize(new Dimension(largura, 0));
        return painel;
    }

    private GridBagConstraints criarGridBagConstraints() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.weightx = 1;
        return gbc;
    }

    private JPanel criarBotoes(JButton salvar, JButton limpar, JButton atualizar) {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painel.add(salvar);
        painel.add(limpar);
        painel.add(atualizar);
        return painel;
    }

    private JScrollPane criarTabela(DefaultTableModel model, String titulo) {
        JTable tabela = new JTable(model);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createTitledBorder(titulo));
        return scroll;
    }

    private DefaultTableModel criarTableModel(Object[] colunas) {
        return new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JTextArea criarTextArea() {
        JTextArea area = new JTextArea();
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }

    private JScrollPane criarScrollTexto(JTextArea area, int altura) {
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(0, altura));
        return scroll;
    }

    private JScrollPane criarScrollLista(JList<?> lista, int altura) {
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setPreferredSize(new Dimension(0, altura));
        return scroll;
    }
}
