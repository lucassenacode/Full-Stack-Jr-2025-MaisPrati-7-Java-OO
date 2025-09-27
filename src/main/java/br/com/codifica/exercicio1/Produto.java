package br.com.codifica.exercicio1;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Produto {

    private String nome;
    private BigDecimal preco;
    private int quantidadeEmEstoque;

    // Construtor que já utiliza os setters para garantir a validação na criação do objeto
    public Produto(String nome, BigDecimal preco, int quantidadeEmEstoque) {
        this.setNome(nome);
        this.setPreco(preco);
        this.setQuantidadeEmEstoque(quantidadeEmEstoque);
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    // Setters com validação
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            // Lança uma exceção se o nome for nulo ou vazio 
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }
        this.nome = nome;
    }

    public void setPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
            // Lança uma exceção se o preço for negativo 
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        // Garante que o preço tenha sempre 2 casas decimais
        this.preco = preco.setScale(2, RoundingMode.HALF_UP);
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) {
            // Lança uma exceção se a quantidade for negativa 
            throw new IllegalArgumentException("A quantidade em estoque не pode ser negativa.");
        }
        this.quantidadeEmEstoque = quantidadeEmEstoque;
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