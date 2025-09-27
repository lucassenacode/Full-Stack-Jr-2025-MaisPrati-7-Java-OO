package br.com.codifica.exercicio7.entidades;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Desenvolvedor extends Funcionario {

    public Desenvolvedor(String nome, BigDecimal salario) {
        // Chama o construtor da classe pai (Funcionario)
        super(nome, salario);
    }

    @Override
    public BigDecimal calcularBonus() {
        // Regra de negócio: 10% do salário para desenvolvedor 
        BigDecimal fatorBonus = new BigDecimal("0.10");
        return getSalario().multiply(fatorBonus).setScale(2, RoundingMode.HALF_UP);
    }
}