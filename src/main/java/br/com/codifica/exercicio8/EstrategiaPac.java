package br.com.codifica.exercicio8;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class EstrategiaPac implements CalculoFreteStrategy {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        // Valide CEP/região e dispare exceções para CEP inválido 
        if (pedido.getCepDestino() == null || !pedido.getCepDestino().matches("\\d{8}")) {
            throw new CepInvalidoException("CEP de destino inválido para cálculo via PAC.");
        }

        // Lógica de cálculo do PAC (ex: 5% do valor do pedido + taxa fixa de R$ 10)
        BigDecimal taxaPorcentagem = pedido.getValorTotal().multiply(new BigDecimal("0.05"));
        BigDecimal taxaFixa = new BigDecimal("10.00");

        return taxaPorcentagem.add(taxaFixa).setScale(2, RoundingMode.HALF_UP);
    }
}