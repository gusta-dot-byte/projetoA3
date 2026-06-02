package br.com.gestao.model;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Projeto {
    private int id;
    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataTerminoPrevista;
    private StatusProjeto status;
    private Usuario gerente;

    public Projeto(String nome, String descricao, String dataInicio, String dataTerminoPrevista, String status, Usuario gerente) {
        this(0, nome, descricao, dataInicio, dataTerminoPrevista, status, gerente);
    }

    public Projeto(int id, String nome, String descricao, String dataInicio, String dataTerminoPrevista, String status, Usuario gerente) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = converterData(dataInicio);
        this.dataTerminoPrevista = converterData(dataTerminoPrevista);
        this.status = StatusProjeto.criar(status);
        this.gerente = gerente;
        validarDados();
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

    public String getDataInicio() {
        return dataInicio.toString();
    }

    public String getDataTerminoPrevista() {
        return dataTerminoPrevista.toString();
    }

    public String getStatus() {
        return status.getNome();
    }

    public StatusProjeto getStatusObjeto() {
        return status;
    }

    public Usuario getGerente() {
        return gerente;
    }

    public String getGerenteCpf() {
        return gerente == null ? "" : gerente.getCpf();
    }

    public String getGerenteNome() {
        return gerente == null ? "" : gerente.getNome();
    }

    private void validarDados() {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Digite o nome do projeto.");
        }

        if (descricao == null || descricao.trim().isEmpty()) {
            descricao = "Sem descricao";
        }

        if (gerente == null) {
            throw new IllegalArgumentException("Selecione um gerente.");
        }

        if (!gerente.getPerfilObjeto().podeGerenciarProjeto()) {
            throw new IllegalArgumentException("O responsavel precisa ser gerente ou administrador.");
        }

        if (dataTerminoPrevista.isBefore(dataInicio)) {
            throw new IllegalArgumentException("Data de termino nao pode ser anterior a data de inicio.");
        }

        nome = nome.trim();
        descricao = descricao.trim();
    }

    private LocalDate converterData(String data) {
        try {
            return LocalDate.parse(data == null ? "" : data.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Use datas no formato AAAA-MM-DD.");
        }
    }

    @Override
    public String toString() {
        return nome + " - " + status;
    }
}
