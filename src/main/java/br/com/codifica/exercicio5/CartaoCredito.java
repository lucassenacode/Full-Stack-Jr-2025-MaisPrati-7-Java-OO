package br.com.codifica.exercicio5;

import java.math.BigDecimal;

public class CartaoCredito extends FormaPagamento {

    private final String numeroCartao;
    private final String nomeTitular;
    private final String cvv;

    public CartaoCredito(String numeroCartao, String nomeTitular, String cvv) {
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.cvv = cvv;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando cartão de crédito...");

        // Validações específicas para CartaoCredito
        if (nomeTitular == null || nomeTitular.trim().isEmpty()) {
            throw new PagamentoInvalidoException("Nome do titular é obrigatório.");
        }
        if (numeroCartao == null || !numeroCartao.matches("\\d{16}")) {
            throw new PagamentoInvalidoException("Número do cartão inválido. Deve conter 16 dígitos.");
        }
        if (cvv == null || !cvv.matches("\\d{3}")) {
            throw new PagamentoInvalidoException("CVV inválido. Deve conter 3 dígitos.");
        }

        System.out.println("Cartão de crédito validado com sucesso!");
    }

    @Override
    public void processarPagamento(BigDecimal valor) {
        // Uma boa prática é sempre validar antes de processar
        validarPagamento(); 

        System.out.printf("Processando R$ %.2f no cartão de crédito final %s...\n",
                valor,
                numeroCartao.substring(12) // Mostra apenas os últimos 4 dígitos
        );
        System.out.println("Pagamento aprovado!\n");
    }
}