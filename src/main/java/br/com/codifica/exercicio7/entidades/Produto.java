package br.com.codifica.exercicio7.entidades;

import br.com.codifica.exercicio7.Identificavel;
import java.math.BigDecimal;
import java.util.UUID;

// Passo 1: Implementar a interface Identificavel com o tipo do ID
public class Produto implements Identificavel<UUID> {

    // Passo 2: Adicionar o atributo do ID
    private final UUID id;
    private final String nome;
    private final BigDecimal preco;

    public Produto(String nome, BigDecimal preco) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio.");
        }
        this.id = UUID.randomUUID(); // Gera um ID único na criação
        this.nome = nome;
        this.preco = preco;
    }

    // Passo 3: Implementar o método getId()
    @Override
    public UUID getId() {
        return this.id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                '}';
    }
}