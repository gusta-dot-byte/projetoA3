package br.com.gestao.model;

public class Usuario extends Pessoa {
    private Perfil perfil;

    public Usuario(String nome, String cpf, String perfil) {
        super(nome, cpf);
        this.perfil = Perfil.criar(perfil);
        validarDados();
    }

    public String getPerfil() {
        return perfil.getNome();
    }

    public Perfil getPerfilObjeto() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = Perfil.criar(perfil);
    }

    private void validarDados() {
        if (perfil == null) {
            throw new IllegalArgumentException("Digite o perfil.");
        }
    }

    @Override
    public String toString() {
        return getNome() + " - " + perfil;
    }
}
