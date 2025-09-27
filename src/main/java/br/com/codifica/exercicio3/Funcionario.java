package br.com.codifica.exercicio3;

import java.math.BigDecimal;

public abstract class Funcionario {
    
    protected String nome; 
    protected BigDecimal salario; 

    public Funcionario(String nome, BigDecimal salario) {
        // Garante que salários sejam positivos 
        if (salario == null || salario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O salário deve ser um valor positivo.");
        }
        this.nome = nome;
        this.salario = salario;
    }

    // Getters 
    public String getNome() {
        return nome;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public abstract BigDecimal calcularBonus();
}