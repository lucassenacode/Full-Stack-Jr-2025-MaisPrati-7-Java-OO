package br.com.codifica.exercicio2;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Produto {

    private String nome;
    private BigDecimal preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, BigDecimal preco, int quantidadeEmEstoque) {
        this.setNome(nome);
        this.setPreco(preco);
        this.setQuantidadeEmEstoque(quantidadeEmEstoque);
    }

    // Getters
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }
    public int getQuantidadeEmEstoque() { return quantidadeEmEstoque; }

    // Setters
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }
        this.nome = nome;
    }

    public void setPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        this.preco = preco.setScale(2, RoundingMode.HALF_UP);
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) {
            throw new IllegalArgumentException("A quantidade em estoque не pode ser negativa.");
        }
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }
    

    public void aplicarDesconto(double porcentagem) {
        // Valida se a porcentagem está no intervalo permitido 
        if (porcentagem < 0 || porcentagem > 50) {
            // Lança uma exceção se a regra for violada 
            throw new IllegalArgumentException("A porcentagem de desconto deve estar entre 0 e 50.");
        }

        // Fator de multiplicação (ex: 20% de desconto = preço * 0.80)
        BigDecimal fatorDesconto = BigDecimal.valueOf(1.0 - (porcentagem / 100.0));
        
        // Calcula o novo preço
        BigDecimal novoPreco = this.preco.multiply(fatorDesconto);
        
        // Atualiza o preço do produto com o valor arredondado
        this.preco = novoPreco.setScale(2, RoundingMode.HALF_UP);
    }


    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", preco=" + String.format("R$ %.2f", preco) +
                ", quantidadeEmEstoque=" + quantidadeEmEstoque +
                '}';
    }
}
