package br.com.gestao.controller;

import br.com.gestao.dao.EquipeDAO;
import br.com.gestao.dao.ProjetoDAO;
import br.com.gestao.dao.UsuarioDAO;
import br.com.gestao.model.Equipe;
import br.com.gestao.model.Projeto;
import br.com.gestao.model.Usuario;
import br.com.gestao.view.MainFrame;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class MainController {
    private final MainFrame view;
    private final UsuarioDAO usuarioDAO;
    private final ProjetoDAO projetoDAO;
    private final EquipeDAO equipeDAO;

    public MainController(MainFrame view, UsuarioDAO usuarioDAO, ProjetoDAO projetoDAO, EquipeDAO equipeDAO) {
        this.view = view;
        this.usuarioDAO = usuarioDAO;
        this.projetoDAO = projetoDAO;
        this.equipeDAO = equipeDAO;
    }

    public void iniciar() {
        configurarAcoes();
        atualizarTudo();
    }

    private void configurarAcoes() {
        view.adicionarAcaoSalvarUsuario(e -> salvarUsuario());
        view.adicionarAcaoLimparUsuario(e -> view.limparFormularioUsuario());
        view.adicionarAcaoAtualizarUsuario(e -> atualizarTudo());

        view.adicionarAcaoSalvarProjeto(e -> salvarProjeto());
        view.adicionarAcaoLimparProjeto(e -> view.limparFormularioProjeto());
        view.adicionarAcaoAtualizarProjeto(e -> atualizarTudo());

        view.adicionarAcaoSalvarEquipe(e -> salvarEquipe());
        view.adicionarAcaoLimparEquipe(e -> view.limparFormularioEquipe());
        view.adicionarAcaoAtualizarEquipe(e -> atualizarTudo());
    }

    private void salvarUsuario() {
        try {
            Usuario usuario = new Usuario(
                    view.getNomeUsuarioInformado(),
                    view.getCpfUsuarioInformado(),
                    view.getPerfilUsuarioInformado()
            );
            usuarioDAO.salvar(usuario);
            view.limparFormularioUsuario();
            atualizarTudo();
            view.mostrarInformacao("Usuario salvo com sucesso.");
        } catch (IllegalArgumentException e) {
            view.mostrarAviso(e.getMessage());
        } catch (SQLException e) {
            view.mostrarErro("Erro ao salvar usuario: " + e.getMessage());
        }
    }

    private void salvarProjeto() {
        try {
            Projeto projeto = new Projeto(
                    view.getNomeProjetoInformado(),
                    view.getDescricaoProjetoInformada(),
                    view.getDataInicioProjetoInformada(),
                    view.getDataTerminoProjetoInformada(),
                    view.getStatusProjetoInformado(),
                    view.getGerenteSelecionado()
            );
            projetoDAO.salvar(projeto);
            view.limparFormularioProjeto();
            atualizarTudo();
            view.mostrarInformacao("Projeto salvo com sucesso.");
        } catch (IllegalArgumentException e) {
            view.mostrarAviso(e.getMessage());
        } catch (SQLException e) {
            view.mostrarErro("Erro ao salvar projeto: " + e.getMessage());
        }
    }

    private void salvarEquipe() {
        try {
            Equipe equipe = new Equipe(
                    view.getNomeEquipeInformado(),
                    view.getDescricaoEquipeInformada(),
                    view.getMembrosSelecionadosEquipe(),
                    view.getProjetosSelecionadosEquipe()
            );
            equipeDAO.salvar(equipe);
            view.limparFormularioEquipe();
            atualizarTudo();
            view.mostrarInformacao("Equipe salva com sucesso.");
        } catch (IllegalArgumentException e) {
            view.mostrarAviso(e.getMessage());
        } catch (SQLException e) {
            view.mostrarErro("Erro ao salvar equipe: " + e.getMessage());
        }
    }

    private void atualizarTudo() {
        try {
            List<Usuario> usuarios = usuarioDAO.listarTodos();
            List<Usuario> gerentes = usuarios.stream()
                    .filter(usuario -> usuario.getPerfilObjeto().podeGerenciarProjeto())
                    .collect(Collectors.toList());
            List<Projeto> projetos = projetoDAO.listarTodos();
            List<Equipe> equipes = equipeDAO.listarTodos();

            view.atualizarTabelaUsuarios(usuarios);
            view.atualizarGerentesDisponiveis(gerentes);
            view.atualizarMembrosDisponiveis(usuarios);
            view.atualizarTabelaProjetos(projetos);
            view.atualizarProjetosDisponiveis(projetos);
            view.atualizarTabelaEquipes(equipes);
        } catch (SQLException e) {
            view.mostrarErro("Erro ao atualizar dados: " + e.getMessage());
        }
    }
}
