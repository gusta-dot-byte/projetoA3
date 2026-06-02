package br.com.gestao.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Equipe {
    private int id;
    private String nome;
    private String descricao;
    private List<Usuario> membros;
    private List<Projeto> projetos;

    public Equipe(String nome, String descricao, List<Usuario> membros, List<Projeto> projetos) {
        this(0, nome, descricao, membros, projetos);
    }

    public Equipe(int id, String nome, String descricao, List<Usuario> membros, List<Projeto> projetos) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.membros = new ArrayList<>();
        this.projetos = new ArrayList<>();
        validarDados();

        if (membros != null) {
            for (Usuario membro : membros) {
                adicionarMembro(membro);
            }
        }

        if (projetos != null) {
            for (Projeto projeto : projetos) {
                adicionarProjeto(projeto);
            }
        }
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public List<Usuario> getMembros() {
        return new ArrayList<>(membros);
    }

    public List<Projeto> getProjetos() {
        return new ArrayList<>(projetos);
    }

    public void adicionarMembro(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Membro nao pode ser nulo.");
        }

        if (!usuario.getPerfilObjeto().podeParticiparEquipe()) {
            throw new IllegalArgumentException("Usuario nao pode participar da equipe.");
        }

        membros.add(usuario);
    }

    public void adicionarProjeto(Projeto projeto) {
        if (projeto == null) {
            throw new IllegalArgumentException("Projeto nao pode ser nulo.");
        }
        projetos.add(projeto);
    }

    public int getQuantidadeMembros() {
        return membros.size();
    }

    public int getQuantidadeProjetos() {
        return projetos.size();
    }

    public String getResumoMembros() {
        if (membros.isEmpty()) {
            return "Sem membros";
        }
        return membros.stream().map(Usuario::getNome).collect(Collectors.joining(", "));
    }

    public String getResumoProjetos() {
        if (projetos.isEmpty()) {
            return "Sem projetos";
        }
        return projetos.stream().map(Projeto::getNome).collect(Collectors.joining(", "));
    }

    private void validarDados() {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Digite o nome da equipe.");
        }

        if (descricao == null || descricao.trim().isEmpty()) {
            descricao = "Sem descricao";
        }

        nome = nome.trim();
        descricao = descricao.trim();
    }
}
