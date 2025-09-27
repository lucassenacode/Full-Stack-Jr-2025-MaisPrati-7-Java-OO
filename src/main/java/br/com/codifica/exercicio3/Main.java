// Local: src/main/java/br/com/codifica/exercicio3/Main.java
package br.com.codifica.exercicio3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Criação dos objetos
        Gerente gerente = new Gerente("Ana Costa", new BigDecimal("12000.00"));
        Desenvolvedor dev1 = new Desenvolvedor("João Silva", new BigDecimal("7500.00"));
        Desenvolvedor dev2 = new Desenvolvedor("Maria Oliveira", new BigDecimal("8200.00"));

        // Coloca diferentes funcionários em uma coleção do tipo List<Funcionario> 
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(gerente);
        funcionarios.add(dev1);
        funcionarios.add(dev2);

        System.out.println("--- Cálculo de Bônus dos Funcionários ---");

        // Percorre a lista e exibe o bônus de cada um 
        for (Funcionario f : funcionarios) {
            // A "mágica" do POLIMORFISMO acontece aqui!
            // O Java sabe qual método calcularBonus() chamar (o do Gerente ou do Desenvolvedor)
            // baseado no tipo real do objeto 'f'.
            BigDecimal bonus = f.calcularBonus();
            
            System.out.printf("Nome: %s, Cargo: %s, Salário: R$ %.2f, Bônus: R$ %.2f\n",
                    f.getNome(),
                    f.getClass().getSimpleName(), // Pega o nome da classe (Gerente, Desenvolvedor)
                    f.getSalario(),
                    bonus
            );
        }
        
        System.out.println("\n--- Testando Validação de Salário ---");
        try {
            new Desenvolvedor("Pedro Invalido", new BigDecimal("-100"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado como esperado: " + e.getMessage());
        }
    }
}