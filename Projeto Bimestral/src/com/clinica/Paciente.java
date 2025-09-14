package com.clinica;

import java.util.concurrent.atomic.AtomicInteger;

public class Paciente {
    private static final AtomicInteger contador = new AtomicInteger(1);
    private int id;
    private String nome;
    private int idade;
    private String sintoma;

    public Paciente(String nome, int idade, String sintoma) {
        this.id = contador.getAndIncrement();
        this.nome = nome;
        this.idade = idade;
        this.sintoma = sintoma;
    }

    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getSintoma() { return sintoma; }

    // Setters
    public void setNome(String nome) { this.nome = nome; }
    public void setIdade(int idade) { this.idade = idade; }
    public void setSintoma(String sintoma) { this.sintoma = sintoma; }

    // Método exibirInfo (não sobrescreve toString)
    public String exibirInfo() {
        return "ID: " + id + " | Nome: " + nome + " | Idade: " + idade + " | Sintoma: " + sintoma;
    }
}