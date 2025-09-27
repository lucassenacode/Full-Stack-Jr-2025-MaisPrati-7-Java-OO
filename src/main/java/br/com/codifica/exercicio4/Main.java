// Local: src/main/java/br/com/codifica/exercicio4/Main.java
package br.com.codifica.exercicio4;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Cria uma lista de IMeioTransporte
        List<IMeioTransporte> veiculos = new ArrayList<>();
        veiculos.add(new Carro());
        veiculos.add(new Bicicleta());
        veiculos.add(new Trem());

        // Percorre e invoca acelerar()/frear() demonstrando polimorfismo
        for (IMeioTransporte veiculo : veiculos) {
            System.out.println("\n--- Testando " + veiculo.getClass().getSimpleName() + " ---");
            try {
                System.out.println("Velocidade inicial: " + veiculo.getVelocidadeAtual());
                veiculo.acelerar();
                veiculo.acelerar();
                veiculo.frear();
                System.out.println("Velocidade final: " + veiculo.getVelocidadeAtual());
            } catch (IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        // Demonstração do tratamento de exceções
        System.out.println("\n\n--- Testando Limites da Bicicleta ---");
        IMeioTransporte bike = new Bicicleta();
        try {
            System.out.println("Acelerando a bicicleta até o limite...");
            // Loop infinito que será interrompido pela exceção
            while (true) {
                bike.acelerar();
            }
        } catch (IllegalStateException e) {
            System.out.println("Exceção capturada como esperado: " + e.getMessage());
        }

        try {
            System.out.println("\nFreando a bicicleta até parar...");
            // Loop infinito que será interrompido pela exceção
            while (true) {
                bike.frear();
            }
        } catch (IllegalStateException e) {
            System.out.println("Exceção capturada como esperado: " + e.getMessage());
        }
    }
}