package br.com.codifica.exercicio4;

public class Bicicleta implements IMeioTransporte {

    private int velocidadeAtual = 0;
    private static final int VELOCIDADE_MAXIMA = 30;
    private static final int INCREMENTO_VELOCIDADE = 2;

    @Override
    public void acelerar() {
        if (velocidadeAtual >= VELOCIDADE_MAXIMA) {
            throw new IllegalStateException("A bicicleta já está na velocidade máxima!");
        }
        this.velocidadeAtual += INCREMENTO_VELOCIDADE;
        System.out.println("Bicicleta acelerando para: " + this.velocidadeAtual + " km/h");
    }

    @Override
    public void frear() {
        if (velocidadeAtual <= 0) {
            throw new IllegalStateException("A bicicleta já está parada!");
        }
        this.velocidadeAtual -= INCREMENTO_VELOCIDADE;
        System.out.println("Bicicleta freando para: " + this.velocidadeAtual + " km/h");
    }

    @Override
    public int getVelocidadeAtual() {
        return this.velocidadeAtual;
    }
}