package br.com.codifica.exercicio8;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {
    public static void main(String[] args) {

        // 1. Criando um pedido de exemplo
        // Usaremos um valor alto (acima de 200) para testar o frete grátis da promoção
        Pedido pedido = new Pedido(new BigDecimal("250.00"), "33230000"); // CEP válido

        // 2. Criando a estratégia promocional via lambda
        // Lógica: Frete grátis para compras acima de R$ 200, senão, frete fixo de R$ 5.00
        CalculoFreteStrategy fretePromocional = p -> {
            if (p.getValorTotal().compareTo(new BigDecimal("200")) > 0) {
                return BigDecimal.ZERO; // Frete grátis
            }
            return new BigDecimal("5.00").setScale(2, RoundingMode.HALF_UP);
        };

        // 3. Mostrando a troca de estratégia em tempo de execução
        System.out.println("--- Demonstração da Troca de Estratégia ---");
        System.out.printf("Valor do Pedido: R$ %.2f\n\n", pedido.getValorTotal());

        // Estratégia 1: Sedex
        pedido.setEstrategiaDeFrete(new EstrategiaSedex());
        BigDecimal custoSedex = pedido.calcularFrete();
        System.out.printf("Custo do frete (Sedex): R$ %.2f\n", custoSedex);

        // Estratégia 2: PAC
        pedido.setEstrategiaDeFrete(new EstrategiaPac());
        BigDecimal custoPac = pedido.calcularFrete();
        System.out.printf("Custo do frete (PAC): R$ %.2f\n", custoPac);

        // Estratégia 3: Promocional com Lambda
        pedido.setEstrategiaDeFrete(fretePromocional);
        BigDecimal custoPromocional = pedido.calcularFrete();
        System.out.printf("Custo do frete (Promocional Lambda): R$ %.2f\n", custoPromocional);
        
        // Estratégia 4: Retirada na Loja
        pedido.setEstrategiaDeFrete(new EstrategiaRetiradaNaLoja());
        BigDecimal custoRetirada = pedido.calcularFrete();
        System.out.printf("Custo do frete (Retirada na Loja): R$ %.2f\n", custoRetirada);

        // 4. Testando a validação de CEP inválido
        System.out.println("\n--- Testando Validação de CEP Inválido ---");
        try {
            Pedido pedidoCepInvalido = new Pedido(new BigDecimal("50.00"), "12345"); // CEP inválido
            pedidoCepInvalido.setEstrategiaDeFrete(new EstrategiaSedex());
            pedidoCepInvalido.calcularFrete();
        } catch (CepInvalidoException e) {
            System.out.println("SUCESSO: Exceção capturada como esperado! Mensagem: " + e.getMessage());
        }
    }
}