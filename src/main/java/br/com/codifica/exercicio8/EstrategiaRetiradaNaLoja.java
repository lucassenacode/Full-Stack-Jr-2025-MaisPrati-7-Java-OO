package br.com.codifica.exercicio8;

import java.math.BigDecimal;

public class EstrategiaRetiradaNaLoja implements CalculoFreteStrategy {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        // Para retirada na loja, o frete é sempre zero.
        return BigDecimal.ZERO;
    }
}