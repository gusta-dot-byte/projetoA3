package br.com.gestao.model;

public abstract class Pessoa {
    private String nome;
    private Cpf cpf;

    protected Pessoa(String nome, String cpf) {
        setNome(nome);
        setCpf(cpf);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Digite o nome.");
        }
        this.nome = nome.trim();
    }

    public String getCpf() {
        return cpf.getNumero();
    }

    public String getCpfFormatado() {
        return cpf.getFormatado();
    }

    public void setCpf(String cpf) {
        this.cpf = new Cpf(cpf);
    }
}
