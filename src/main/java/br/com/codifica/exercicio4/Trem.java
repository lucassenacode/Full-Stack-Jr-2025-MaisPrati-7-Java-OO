package br.com.codifica.exercicio4;

public class Trem implements IMeioTransporte {

    private int velocidadeAtual = 0;
    private static final int VELOCIDADE_MAXIMA = 120;
    private static final int INCREMENTO_VELOCIDADE = 5;

    @Override
    public void acelerar() {
        if (velocidadeAtual >= VELOCIDADE_MAXIMA) {
            throw new IllegalStateException("O trem já está na velocidade máxima!");
        }
        this.velocidadeAtual += INCREMENTO_VELOCIDADE;
        System.out.println("Trem acelerando para: " + this.velocidadeAtual + " km/h");
    }

    @Override
    public void frear() {
        if (velocidadeAtual <= 0) {
            throw new IllegalStateException("O trem já está parado!");
        }
        this.velocidadeAtual -= INCREMENTO_VELOCIDADE;
        System.out.println("Trem freando para: " + this.velocidadeAtual + " km/h");
    }

    @Override
    public int getVelocidadeAtual() {
        return this.velocidadeAtual;
    }
}