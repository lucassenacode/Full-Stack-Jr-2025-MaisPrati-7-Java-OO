package br.com.codifica.exercicio7.entidades;

import br.com.codifica.exercicio7.Identificavel;
import java.math.BigDecimal;

public abstract class Funcionario implements Identificavel<Long> {

    private static long proximoId = 1L;

    private final Long id;
    protected String nome;
    protected BigDecimal salario;

    public Funcionario(String nome, BigDecimal salario) {
        if (salario == null || salario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O salário deve ser positivo.");
        }
        this.id = proximoId++;
        this.nome = nome;
        this.salario = salario;
    }
    
    @Override
    public Long getId() {
        return this.id;
    }

    public String getNome() {
        return nome;
    }

    // MÉTODO QUE ESTAVA FALTANDO
    public BigDecimal getSalario() {
        return salario;
    }

    // MÉTODO ABSTRATO QUE ESTAVA FALTANDO
    public abstract BigDecimal calcularBonus();
    
    @Override
    public String toString() {
        return String.format("Funcionario{id=%d, nome='%s', salario=R$%.2f}",
                id, nome, salario);
    }
}