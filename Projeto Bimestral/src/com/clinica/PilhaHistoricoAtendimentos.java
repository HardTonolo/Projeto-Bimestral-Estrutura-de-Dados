package com.clinica;

import java.util.Stack;

public class PilhaHistoricoAtendimentos {
    private Stack<Paciente> historico;

    public PilhaHistoricoAtendimentos() {
        this.historico = new Stack<>();
    }

    public void adicionarAoHistorico(Paciente p) {
        historico.push(p);
    }

    public Paciente verUltimoAtendido() {
        if (historico.isEmpty()) {
            return null;
        }
        return historico.peek();
    }

    public void mostrarHistorico() {
        if (historico.isEmpty()) {
            System.out.println("Nenhum paciente foi atendido ainda.");
            return;
        }

        System.out.println("\n=== HISTÓRICO DE ATENDIMENTOS (mais recente primeiro) ===");
        // Percorre do topo (size-1) até a base (0) sem usar ListIterator
        for (int i = historico.size() - 1; i >= 0; i--) {
            System.out.println(historico.get(i).exibirInfo());
        }
        System.out.println("Total de pacientes atendidos: " + historico.size() + "\n");
    }
}