package br.edu.fateczl.projetoint.view;

import br.edu.fateczl.projetoint.controller.ArvoreController;

public class Main {

    public static void main(String[] args) {

        // a) Vetor fixo
        int[] valores = {33, 15, 41, 38, 47, 34, 49, 43};

        // b) Inicialização da BST
        ArvoreController controller = new ArvoreController();

        // c) Inserção
        System.out.println("=== Inserindo valores na BST ===");
        for (int v : valores) {
            controller.inserir(v);
            System.out.println("Inserido: " + v);
        }

        // d) Traversals
        try {
            System.out.println("\n=== Pré-fixo ===");
            controller.prefixo();
            System.out.println();

            System.out.println("\n=== In-fixo ===");
            controller.infixo();
            System.out.println();

            System.out.println("\n=== Pós-fixo ===");
            controller.posfixo();
            System.out.println();

        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}