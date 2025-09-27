package br.com.codifica.exercicio5;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Boleto extends FormaPagamento {

    private final String codigoDeBarras;
    private final LocalDate dataVencimento;

    public Boleto(String codigoDeBarras, LocalDate dataVencimento) {
        this.codigoDeBarras = codigoDeBarras;
        this.dataVencimento = dataVencimento;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando boleto...");

        // Validações específicas para Boleto
        if (codigoDeBarras == null || !codigoDeBarras.matches("^\\d{48}$")) {
            throw new PagamentoInvalidoException("Código de barras do boleto é inválido. Deve conter 48 dígitos numéricos.");
        }
        if (dataVencimento == null || dataVencimento.isBefore(LocalDate.now())) {
            throw new PagamentoInvalidoException("Boleto vencido. Data de vencimento: " + dataVencimento);
        }

        System.out.println("Boleto validado com sucesso!");
    }

    @Override
    public void processarPagamento(BigDecimal valor) {
        // Sempre validar antes de processar
        validarPagamento();

        System.out.printf("Processando pagamento de R$ %.2f para o boleto %s...\n",
                valor,
                codigoDeBarras.substring(0, 12) + "...");
        System.out.println("Pagamento do boleto registrado! Aguardando compensação.\n");
    }
}