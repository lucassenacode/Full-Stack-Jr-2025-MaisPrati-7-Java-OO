package br.com.codifica.exercicio2;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        
        // --- Demonstração de um desconto válido ---
        System.out.println("--- Testando desconto válido ---");
        try {
            Produto tv = new Produto("Smart TV 50\"", new BigDecimal("2500.00"), 10);
            System.out.println("Preço original: " + tv); // Mostra o preço antes 

            tv.aplicarDesconto(15.0); // Aplicando 15% de desconto

            System.out.println("Preço com desconto: " + tv); // Mostra o preço depois 

        } catch (IllegalArgumentException e) {
            System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
        }

        // --- Demonstração de uma tentativa de desconto inválido ---
        System.out.println("\n--- Testando desconto inválido (60%) ---");
        try {
            Produto celular = new Produto("Smartphone XPTO", new BigDecimal("3000.00"), 20);
            System.out.println("Produto: " + celular);
            
            // Tentativa de aplicar um desconto fora do limite 
            celular.aplicarDesconto(60.0); 

            // Se chegar aqui, o teste falhou
            System.out.println("O desconto inválido foi aplicado incorretamente.");

        } catch (IllegalArgumentException e) {
            // Reação a entradas inválidas 
            System.out.println("Erro capturado como esperado: " + e.getMessage());
        }
    }
}
