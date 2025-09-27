package br.com.codifica.exercicio6;

import java.math.BigDecimal;
import java.util.Objects;

public final class ItemCarrinho {

    private final Produto produto;
    private final int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto не pode ser nulo.");
        }
        // Valide quantidades > 0 
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    /**
     * Calcula o subtotal para este item (preço do produto * quantidade).
     * @return Um novo objeto Dinheiro representando o subtotal.
     */
    public Dinheiro getSubtotal() {
        BigDecimal subtotalValor = produto.getPreco().getValor()
                .multiply(new BigDecimal(this.quantidade));
        return new Dinheiro(subtotalValor, produto.getPreco().getMoeda());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemCarrinho that = (ItemCarrinho) o;
        return quantidade == that.quantidade && Objects.equals(produto, that.produto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(produto, quantidade);
    }

    @Override
    public String toString() {
        return "ItemCarrinho{" +
                "produto=" + produto +
                ", quantidade=" + quantidade +
                ", subtotal=" + getSubtotal() +
                '}';
    }
}