package br.com.gestao.model;

import java.util.Arrays;
import java.util.List;

public class Usuario {
    private static final List<String> PERFIS_VALIDOS = Arrays.asList(
            "Administrador",
            "Gerente",
            "Colaborador"
    );

    private String nome;
    private String cpf;
    private String perfil;

    public Usuario(String nome, String cpf, String perfil) {
        this.nome = nome;
        this.cpf = cpf;
        this.perfil = perfil;
        validarDados();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    private void validarDados() {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Digite o nome.");
        }

        if (perfil == null || perfil.trim().isEmpty()) {
            throw new IllegalArgumentException("Digite o perfil.");
        }

        if (cpf == null) {
            cpf = "";
        }

        cpf = cpf.replace(".", "").replace("-", "").trim();

        if (cpf.length() != 11) {
            throw new IllegalArgumentException("CPF precisa ter 11 numeros.");
        }

        nome = nome.trim();
        perfil = normalizarPerfil(perfil);
    }

    private String normalizarPerfil(String perfilInformado) {
        String perfilNormalizado = perfilInformado.trim();

        for (String perfilValido : PERFIS_VALIDOS) {
            if (perfilValido.equalsIgnoreCase(perfilNormalizado)) {
                return perfilValido;
            }
        }

        throw new IllegalArgumentException("Perfil invalido.");
    }

    @Override
    public String toString() {
        return nome + " - " + perfil;
    }
}
