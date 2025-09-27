package br.com.codifica.exercicio6;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Carrinho {

    private final List<ItemCarrinho> itens;
    private final BigDecimal cupomDesconto; 

    public Carrinho() {
        this.itens = Collections.emptyList();
        this.cupomDesconto = BigDecimal.ZERO;
    }


    private Carrinho(List<ItemCarrinho> itens, BigDecimal cupomDesconto) {
        // Cria uma cópia defensiva e a torna não-modificável
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
        this.cupomDesconto = cupomDesconto;
    }

 
    public Carrinho adicionarItem(Produto produto, int quantidade) {
        List<ItemCarrinho> novosItens = new ArrayList<>(this.itens);
        novosItens.add(new ItemCarrinho(produto, quantidade));
        // Retorna um novo carrinho com a nova lista de itens
        return new Carrinho(novosItens, this.cupomDesconto);
    }

  
    public Carrinho removerItem(Produto produto) {
        List<ItemCarrinho> novosItens = new ArrayList<>();
        for (ItemCarrinho item : this.itens) {
            if (!item.getProduto().equals(produto)) {
                novosItens.add(item);
            }
        }
        // Retorna um novo carrinho com a nova lista de itens
        return new Carrinho(novosItens, this.cupomDesconto);
    }


    public Carrinho aplicarCupom(BigDecimal porcentagem) {
        // Limite cupons a 30%
        if (porcentagem.compareTo(BigDecimal.ZERO) < 0 || porcentagem.compareTo(new BigDecimal("30")) > 0) {
            throw new IllegalArgumentException("Cupom de desconto inválido. Deve ser entre 0 e 30%.");
        }
        // Retorna um novo carrinho com a mesma lista de itens, mas com o novo cupom
        return new Carrinho(this.itens, porcentagem);
    }

 
    public Dinheiro getTotal() {
        // 1. Calcula o subtotal (soma dos subtotais de todos os itens)
        BigDecimal subtotal = BigDecimal.ZERO;
        for (ItemCarrinho item : this.itens) {
            subtotal = subtotal.add(item.getSubtotal().getValor());
        }

        // 2. Aplica o desconto do cupom
        BigDecimal fatorDesconto = BigDecimal.ONE.subtract(cupomDesconto.divide(new BigDecimal("100")));
        BigDecimal totalComDesconto = subtotal.multiply(fatorDesconto);

        // 3. Aplica o arredondamento bancário (HALF_EVEN)
        BigDecimal totalFinal = totalComDesconto.setScale(2, RoundingMode.HALF_EVEN);

        // Assumindo que todos os itens têm a mesma moeda (simplificação)
        Moeda moeda = itens.isEmpty() ? Moeda.BRL : itens.get(0).getProduto().getPreco().getMoeda();
        
        return new Dinheiro(totalFinal, moeda);
    }

    public List<ItemCarrinho> getItens() {
        // A lista retornada já é não-modificável
        return itens;
    }

    @Override
    public String toString() {
        return "Carrinho{" +
                "itens=" + itens +
                ", cupomDesconto=" + cupomDesconto + "%" +
                ", total=" + getTotal() +
                '}';
    }
}