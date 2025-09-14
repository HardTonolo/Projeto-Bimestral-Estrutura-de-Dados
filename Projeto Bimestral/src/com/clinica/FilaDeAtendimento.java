package com.clinica;

import java.util.LinkedList;

public class FilaDeAtendimento {
    private LinkedList<Paciente> fila;

    public FilaDeAtendimento() {
        this.fila = new LinkedList<>();
    }

    public void adicionarPaciente(Paciente p) {
        fila.addLast(p);
    }

    public Paciente atenderPaciente() {
        return fila.pollFirst();
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public void mostrarFila() {
        if (estaVazia()) {
            System.out.println("A fila de atendimento está vazia.");
            return;
        }

        System.out.println("\n=== FILA DE ATENDIMENTO ===");
        for (Paciente paciente : fila) {
            System.out.println(paciente.exibirInfo());
        }
        System.out.println("Total de pacientes na fila: " + fila.size() + "\n");
    }
}