package br.com.codifica.exercicio6;

import java.math.BigDecimal;
import java.util.Objects;

public final class Dinheiro { 

    private final BigDecimal valor; 
    private final Moeda moeda;   

    public Dinheiro(BigDecimal valor, Moeda moeda) {
        // Validação para proibir valores negativos
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O valor monetário не pode ser nulo ou negativo.");
        }
        if (moeda == null) {
            throw new IllegalArgumentException("A moeda не pode ser nula.");
        }
        this.valor = valor;
        this.moeda = moeda;
    }

    // Getters para acessar os valores, mas sem setters
    public BigDecimal getValor() {
        return valor;
    }

    public Moeda getMoeda() {
        return moeda;
    }
    
    // Implementação de equals/hashCode coerentes
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dinheiro dinheiro = (Dinheiro) o;
        
        return valor.compareTo(dinheiro.valor) == 0 && moeda == dinheiro.moeda;
    }

    @Override
    public int hashCode() {
        // Gera um hash code baseado no conteúdo (valor e moeda)
        return Objects.hash(valor, moeda);
    }

    @Override
    public String toString() {
        return moeda.getSimbolo() + " " + valor.setScale(2);
    }
}