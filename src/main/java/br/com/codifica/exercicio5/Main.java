package br.com.codifica.exercicio5;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Lista polimórfica que aceita qualquer objeto que seja uma FormaPagamento
        List<FormaPagamento> formasDePagamento = new ArrayList<>();

        // Adicionando instâncias VÁLIDAS
        formasDePagamento.add(new CartaoCredito("1111222233334444", "Lucas Sena", "123"));
        formasDePagamento.add(new Boleto("123456789012345678901234567890123456789012345678", LocalDate.now().plusDays(10)));
        formasDePagamento.add(new Pix("meu.email@valido.com", TipoChavePix.EMAIL));
        
        // Adicionando instâncias INVÁLIDAS para testar as exceções
        formasDePagamento.add(new CartaoCredito("1111", "Titular Valido", "123")); // Número inválido
        formasDePagamento.add(new Boleto("12345", LocalDate.now().plusDays(5))); // Código de barras inválido
        formasDePagamento.add(new Boleto("987654321098765432109876543210987654321098765432", LocalDate.now().minusDays(1))); // Boleto vencido
        formasDePagamento.add(new Pix("chave-cpf-invalida", TipoChavePix.CPF)); // CPF com formato inválido

        // Valor a ser pago
        BigDecimal valorPagamento = new BigDecimal("150.75");

        // Simula o uso de cada forma por polimorfismo
        for (FormaPagamento forma : formasDePagamento) {
            System.out.println("--- Tentando processar pagamento com " + forma.getClass().getSimpleName() + " ---");
            
            try {
                // Tenta processar o pagamento. A validação ocorre dentro deste método.
                forma.processarPagamento(valorPagamento);
            } catch (PagamentoInvalidoException e) {
                // Trata erros de validação com exceções específicas
                System.out.println("!!! FALHA NA VALIDAÇÃO: " + e.getMessage() + "\n");
            }
        }
    }
}