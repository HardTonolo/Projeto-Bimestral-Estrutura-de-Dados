package com.clinica;

import java.util.Scanner;

public class GerenciadorClinica {
    private static FilaDeAtendimento fila;
    private static PilhaHistoricoAtendimentos historico;
    private static Scanner scanner;

    public static void main(String[] args) {
        fila = new FilaDeAtendimento();
        historico = new PilhaHistoricoAtendimentos();
        scanner = new Scanner(System.in);

        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Digite sua opção: ");

            if (opcao == 1) {
                adicionarPaciente();
            } else if (opcao == 2) {
                atenderPaciente();
            } else if (opcao == 3) {
                fila.mostrarFila();
            } else if (opcao == 4) {
                historico.mostrarHistorico();
            } else if (opcao == 5) {
                System.out.println("Encerrando o sistema...");
            } else {
                System.out.println("Opção inválida! Digite um número entre 1 e 5.");
            }

            if (opcao != 5) {
                System.out.println("Pressione Enter para continuar...");
                scanner.nextLine();
            }

        } while (opcao != 5);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("SISTEMA DE GERENCIAMENTO DA CLÍNICA MÉDICA");
        System.out.println("=".repeat(50));
        System.out.println("1. Adicionar novo paciente à fila");
        System.out.println("2. Atender próximo paciente");
        System.out.println("3. Exibir fila de atendimento");
        System.out.println("4. Exibir histórico de atendimentos");
        System.out.println("5. Sair");
        System.out.println("=".repeat(50));
    }

    private static int lerInteiro(String mensagem) {
        int valor = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensagem);
            if (scanner.hasNextInt()) {
                valor = scanner.nextInt();
                valido = true;
            } else {
                System.out.println("Entrada inválida! Digite um número inteiro.");
                scanner.next(); // Limpa o buffer
            }
            scanner.nextLine(); // Limpa o restante da linha
        }

        return valor;
    }

    private static void adicionarPaciente() {
        System.out.println("\n=== ADICIONAR NOVO PACIENTE ===");

        System.out.print("Nome do paciente: ");
        String nome = scanner.nextLine().trim();

        int idade = lerInteiro("Idade do paciente: ");

        System.out.print("Sintoma/Queixa: ");
        String sintoma = scanner.nextLine().trim();

        if (nome.isEmpty() || sintoma.isEmpty()) {
            System.out.println("Erro: Nome e sintoma não podem estar vazios.");
            return;
        }

        Paciente novoPaciente = new Paciente(nome, idade, sintoma);
        fila.adicionarPaciente(novoPaciente);

        System.out.println("Paciente adicionado com sucesso!");
        System.out.println(novoPaciente.exibirInfo());
    }

    private static void atenderPaciente() {
        System.out.println("\n=== ATENDER PRÓXIMO PACIENTE ===");

        if (fila.estaVazia()) {
            System.out.println("Não há pacientes na fila para atendimento.");
            return;
        }

        Paciente pacienteAtendido = fila.atenderPaciente();
        historico.adicionarAoHistorico(pacienteAtendido);

        System.out.println("Paciente atendido:");
        System.out.println(pacienteAtendido.exibirInfo());
    }
}