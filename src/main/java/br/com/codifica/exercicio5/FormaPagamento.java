package br.com.codifica.exercicio5;

import java.math.BigDecimal;

/* Classe abstrata que define o contrato base para todas as formas de pagamento.*/
public abstract class FormaPagamento {

    public abstract void validarPagamento() throws PagamentoInvalidoException;


    public abstract void processarPagamento(BigDecimal valor);

}