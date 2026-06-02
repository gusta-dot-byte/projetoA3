package br.com.gestao.model;

public class Cpf {
    private final String numero;

    public Cpf(String numero) {
        this.numero = normalizar(numero);
        validar();
    }

    public String getNumero() {
        return numero;
    }

    public String getFormatado() {
        return numero.substring(0, 3) + "." +
                numero.substring(3, 6) + "." +
                numero.substring(6, 9) + "-" +
                numero.substring(9);
    }

    private String normalizar(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.replace(".", "").replace("-", "").trim();
    }

    private void validar() {
        if (!numero.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF precisa ter 11 numeros.");
        }

        if (numero.chars().distinct().count() == 1) {
            throw new IllegalArgumentException("CPF invalido.");
        }

        if (!digitoValido(9) || !digitoValido(10)) {
            throw new IllegalArgumentException("CPF invalido.");
        }
    }

    private boolean digitoValido(int posicaoDigito) {
        int soma = 0;
        int pesoInicial = posicaoDigito + 1;

        for (int i = 0; i < posicaoDigito; i++) {
            soma += Character.getNumericValue(numero.charAt(i)) * (pesoInicial - i);
        }

        int resto = soma % 11;
        int digitoCalculado = resto < 2 ? 0 : 11 - resto;
        int digitoInformado = Character.getNumericValue(numero.charAt(posicaoDigito));
        return digitoCalculado == digitoInformado;
    }

    @Override
    public String toString() {
        return getFormatado();
    }
}
