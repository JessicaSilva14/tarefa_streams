package br.com.jessica.model;

public class Pessoa {
    private String nome;
    private String sexo;

    public Pessoa(String nome, String sexo) {
        this.nome = nome.trim();
        this.sexo = sexo.trim().toLowerCase();
    }

    public String getNome() {
        return nome;
    }

    public String getSexo() {
        return sexo;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Sexo: " + (sexo.equalsIgnoreCase("feminino") ? "Feminino" : "Masculino");
    }
}