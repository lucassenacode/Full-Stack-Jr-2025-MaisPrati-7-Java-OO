package br.com.codifica.exercicio8;

import java.math.BigDecimal;

public class Pedido {

    private final BigDecimal valorTotal;
    private final String cepDestino;

    // Campo para armazenar a estratégia de frete atual. Não é 'final' para que possa ser trocada.
    private CalculoFreteStrategy estrategiaDeFrete;

    public Pedido(BigDecimal valorTotal, String cepDestino) {
        this.valorTotal = valorTotal;
        this.cepDestino = cepDestino;
    }

    // Permite a injeção/troca da estratégia no Pedido
    public void setEstrategiaDeFrete(CalculoFreteStrategy estrategiaDeFrete) {
        this.estrategiaDeFrete = estrategiaDeFrete;
    }

    /**
     * Calcula o frete delegando a responsabilidade para a estratégia atual.
     * @return O valor do frete calculado pela estratégia.
     */
    public BigDecimal calcularFrete() {
        if (estrategiaDeFrete == null) {
            throw new IllegalStateException("Nenhuma estratégia de frete foi definida para o pedido.");
        }
        // Delega o cálculo para o objeto da estratégia
        return this.estrategiaDeFrete.calcular(this);
    }

    // Getters para que as estratégias possam acessar os dados do pedido
    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public String getCepDestino() {
        return cepDestino;
    }
}