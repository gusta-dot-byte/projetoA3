package br.com.gestao.model;

import java.util.Arrays;
import java.util.List;

public class StatusProjeto {
    public static final StatusProjeto PLANEJADO = new StatusProjeto("Planejado");
    public static final StatusProjeto EM_ANDAMENTO = new StatusProjeto("Em andamento");
    public static final StatusProjeto CONCLUIDO = new StatusProjeto("Concluido");
    public static final StatusProjeto CANCELADO = new StatusProjeto("Cancelado");

    private static final List<StatusProjeto> STATUS_VALIDOS = Arrays.asList(
            PLANEJADO,
            EM_ANDAMENTO,
            CONCLUIDO,
            CANCELADO
    );

    private final String nome;

    private StatusProjeto(String nome) {
        this.nome = nome;
    }

    public static StatusProjeto criar(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Selecione o status do projeto.");
        }

        String nomeNormalizado = nome.trim();
        for (StatusProjeto status : STATUS_VALIDOS) {
            if (status.nome.equalsIgnoreCase(nomeNormalizado)) {
                return status;
            }
        }

        throw new IllegalArgumentException("Status invalido.");
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }
}
