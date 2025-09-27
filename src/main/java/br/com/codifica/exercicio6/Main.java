package br.com.codifica.exercicio6;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Demonstração do Fluxo de um Carrinho Imutável ---\n");

        // 1. Criando os produtos disponíveis na loja
        Produto notebook = new Produto("Notebook Gamer", new Dinheiro(new BigDecimal("7500.00"), Moeda.BRL));
        Produto mouse = new Produto("Mouse Gamer", new Dinheiro(new BigDecimal("250.50"), Moeda.BRL));
        Produto teclado = new Produto("Teclado Mecânico", new Dinheiro(new BigDecimal("450.99"), Moeda.BRL));

        // 2. O carrinho começa vazio
        Carrinho carrinho1 = new Carrinho();
        System.out.println("1. Carrinho inicial: " + carrinho1);

        // 3. Adicionando o primeiro item. Isso cria um NOVO carrinho (carrinho2)
        Carrinho carrinho2 = carrinho1.adicionarItem(notebook, 1);
        System.out.println("\n2. Adicionando Notebook...");
        System.out.println("   - Carrinho antigo (carrinho1) permanece inalterado: " + carrinho1);
        System.out.println("   - Novo carrinho (carrinho2) com o item: " + carrinho2);
        
        // 4. Adicionando mais itens em sequência. Cada chamada retorna um novo carrinho.
        Carrinho carrinho3 = carrinho2.adicionarItem(mouse, 2).adicionarItem(teclado, 1);
        System.out.println("\n3. Adicionando 2x Mouse e 1x Teclado...");
        System.out.println("   - Novo carrinho (carrinho3) com todos os itens: " + carrinho3);
        
        // 5. Removendo um item. Isso cria um NOVO carrinho (carrinho4)
        Carrinho carrinho4 = carrinho3.removerItem(mouse);
        System.out.println("\n4. Removendo todos os mouses...");
        System.out.println("   - Carrinho antigo (carrinho3) permanece inalterado: " + carrinho3);
        System.out.println("   - Novo carrinho (carrinho4) sem o mouse: " + carrinho4);

        // 6. Aplicando um cupom de desconto. Isso cria um NOVO carrinho (carrinho5)
        Carrinho carrinho5 = carrinho4.aplicarCupom(new BigDecimal("10")); // 10% de desconto
        System.out.println("\n5. Aplicando cupom de 10%...");
        System.out.println("   - Carrinho antigo (carrinho4) sem cupom: " + carrinho4.getTotal());
        System.out.println("   - Novo carrinho (carrinho5) com desconto: " + carrinho5.getTotal());
        System.out.println("   - Detalhes do carrinho final: " + carrinho5);

        // 7. Demonstração das validações com try-catch
        System.out.println("\n--- Testando Validações ---\n");

        // Tentando adicionar item com quantidade inválida
        try {
            System.out.println("Tentando adicionar item com quantidade 0...");
            carrinho1.adicionarItem(notebook, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("SUCESSO: Exceção capturada como esperado! Mensagem: " + e.getMessage());
        }

        // Tentando aplicar um cupom com valor inválido
        try {
            System.out.println("\nTentando aplicar cupom de 35% (limite é 30%)...");
            carrinho1.aplicarCupom(new BigDecimal("35"));
        } catch (IllegalArgumentException e) {
            System.out.println("SUCESSO: Exceção capturada como esperado! Mensagem: " + e.getMessage());
        }
    }
}