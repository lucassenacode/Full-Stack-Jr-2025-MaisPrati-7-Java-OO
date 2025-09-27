package br.com.codifica.exercicio5;

import java.math.BigDecimal;
import java.util.UUID;

public class Pix extends FormaPagamento {

    private final String chavePix;
    private final TipoChavePix tipoChave;

    public Pix(String chavePix, TipoChavePix tipoChave) {
        this.chavePix = chavePix;
        this.tipoChave = tipoChave;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando chave Pix...");

        if (chavePix == null || chavePix.trim().isEmpty()) {
            throw new PagamentoInvalidoException("Chave Pix não pode ser nula ou vazia.");
        }

        // Validação específica baseada no tipo da chave Pix
        switch (tipoChave) {
            case CPF:
                if (!chavePix.matches("\\d{11}")) {
                    throw new PagamentoInvalidoException("Chave Pix (CPF) inválida. Deve conter 11 dígitos.");
                }
                break;
            case EMAIL:
                if (!chavePix.contains("@")) {
                    throw new PagamentoInvalidoException("Chave Pix (E-mail) inválida. Formato incorreto.");
                }
                break;
            case TELEFONE:
                // Validação simples para telefone (ex: +5511987654321)
                if (!chavePix.matches("^\\+\\d{12,13}$")) {
                     throw new PagamentoInvalidoException("Chave Pix (Telefone) inválida. Formato incorreto (ex: +55119...)).");
                }
                break;
            case ALEATORIA:
                // Valida se a chave aleatória está no formato UUID
                try {
                    UUID.fromString(chavePix);
                } catch (IllegalArgumentException e) {
                    throw new PagamentoInvalidoException("Chave Pix (Aleatória) inválida. Formato UUID esperado.");
                }
                break;
            default:
                throw new PagamentoInvalidoException("Tipo de chave Pix desconhecido.");
        }

        System.out.println("Chave Pix validada com sucesso!");
    }

    @Override
    public void processarPagamento(BigDecimal valor) {
        // Valida antes de processar
        validarPagamento();

        System.out.printf("Processando transferência Pix de R$ %.2f para a chave (%s) %s...\n",
                valor,
                tipoChave,
                chavePix
        );
        System.out.println("Transferência Pix realizada com sucesso!\n");
    }
}