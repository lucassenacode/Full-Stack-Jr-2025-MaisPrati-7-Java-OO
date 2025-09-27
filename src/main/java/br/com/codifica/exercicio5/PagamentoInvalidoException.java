package br.com.codifica.exercicio5;
public class PagamentoInvalidoException extends RuntimeException {

    public PagamentoInvalidoException(String message) {
        // Passa a mensagem de erro para o construtor da classe pai (RuntimeException)
        super(message);
    }
}