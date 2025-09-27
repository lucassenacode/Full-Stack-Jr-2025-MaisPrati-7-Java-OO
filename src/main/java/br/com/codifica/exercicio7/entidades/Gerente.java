package br.com.codifica.exercicio7.entidades;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Gerente extends Funcionario {

    public Gerente(String nome, BigDecimal salario) {
        // Chama o construtor da classe pai (Funcionario)
        super(nome, salario);
    }

    @Override
    public BigDecimal calcularBonus() {
        // Regra de negócio: 20% do salário para gerente 
        BigDecimal fatorBonus = new BigDecimal("0.20");
        return getSalario().multiply(fatorBonus).setScale(2, RoundingMode.HALF_UP);
    }
}