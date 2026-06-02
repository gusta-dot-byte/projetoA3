package br.com.gestao.model;

import java.util.Arrays;
import java.util.List;

public class Perfil {
    public static final Perfil ADMINISTRADOR = new Perfil("Administrador", "Acesso completo ao sistema");
    public static final Perfil GERENTE = new Perfil("Gerente", "Responsavel por projetos");
    public static final Perfil COLABORADOR = new Perfil("Colaborador", "Participante de equipes");

    private static final List<Perfil> PERFIS_VALIDOS = Arrays.asList(
            ADMINISTRADOR,
            GERENTE,
            COLABORADOR
    );

    private final String nome;
    private final String descricao;

    private Perfil(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public static Perfil criar(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Digite o perfil.");
        }

        String nomeNormalizado = nome.trim();
        for (Perfil perfil : PERFIS_VALIDOS) {
            if (perfil.nome.equalsIgnoreCase(nomeNormalizado)) {
                return perfil;
            }
        }

        throw new IllegalArgumentException("Perfil invalido.");
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean podeGerenciarProjeto() {
        return this == ADMINISTRADOR || this == GERENTE;
    }

    public boolean podeParticiparEquipe() {
        return this == ADMINISTRADOR || this == GERENTE || this == COLABORADOR;
    }

    @Override
    public String toString() {
        return nome;
    }
}
