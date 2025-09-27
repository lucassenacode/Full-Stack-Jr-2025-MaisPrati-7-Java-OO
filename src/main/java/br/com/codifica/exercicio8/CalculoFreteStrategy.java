package br.com.codifica.exercicio8;

import java.math.BigDecimal;


@FunctionalInterface
public interface CalculoFreteStrategy {

  
    BigDecimal calcular(Pedido pedido);
}