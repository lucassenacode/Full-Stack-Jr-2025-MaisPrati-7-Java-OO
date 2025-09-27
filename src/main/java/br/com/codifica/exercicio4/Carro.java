package br.com.codifica.exercicio4;

public class Carro implements IMeioTransporte {

    private int velocidadeAtual = 0;
    private static final int VELOCIDADE_MAXIMA = 180;
    private static final int INCREMENTO_VELOCIDADE = 10;

    @Override
    public void acelerar() {
        if (velocidadeAtual >= VELOCIDADE_MAXIMA) {
            throw new IllegalStateException("O carro já está na velocidade máxima!");
        }
        this.velocidadeAtual += INCREMENTO_VELOCIDADE;
        System.out.println("Carro acelerando para: " + this.velocidadeAtual + " km/h");
    }

    @Override
    public void frear() {
        if (velocidadeAtual <= 0) {
            throw new IllegalStateException("O carro já está parado!");
        }
        this.velocidadeAtual -= INCREMENTO_VELOCIDADE;
        System.out.println("Carro freando para: " + this.velocidadeAtual + " km/h");
    }

    @Override
    public int getVelocidadeAtual() {
        return this.velocidadeAtual;
    }
}