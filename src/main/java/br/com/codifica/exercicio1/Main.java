package br.com.codifica.exercicio1;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Demonstração de Uso Válido ---");
        try {
            // Criando uma instância válida
            Produto produto1 = new Produto("Notebook Gamer", new BigDecimal("7500.00"), 15);
            System.out.println("Produto criado: " + produto1);

            // Alterando valores para outros dados válidos
            produto1.setPreco(new BigDecimal("7350.55"));
            produto1.setQuantidadeEmEstoque(12);
            System.out.println("Produto alterado: " + produto1);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro inesperado durante o uso válido: " + e.getMessage());
        }

        System.out.println("\n--- Demonstração de Atribuições Inválidas ---");

        // 1. Tentando criar produto com nome nulo
        try {
            new Produto(null, new BigDecimal("20.00"), 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado (nome nulo): " + e.getMessage());
        }

        // 2. Tentando criar produto com nome vazio
        try {
            new Produto("  ", new BigDecimal("30.00"), 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado (nome vazio): " + e.getMessage());
        }

        // 3. Tentando alterar para um preço negativo
        try {
            Produto produtoValido = new Produto("Mouse", new BigDecimal("150.00"), 30);
            System.out.println("\nProduto para teste: " + produtoValido);
            produtoValido.setPreco(new BigDecimal("-0.01"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado (preço negativo): " + e.getMessage());
        }

        // 4. Tentando alterar para uma quantidade negativa
        try {
            Produto produtoValido = new Produto("Teclado Mecânico", new BigDecimal("450.00"), 50);
            System.out.println("Produto para teste: " + produtoValido);
            produtoValido.setQuantidadeEmEstoque(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado (quantidade negativa): " + e.getMessage());
        }
    }
}