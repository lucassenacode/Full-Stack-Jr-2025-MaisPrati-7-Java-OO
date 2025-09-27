package br.com.codifica.exercicio7;

import br.com.codifica.exercicio7.entidades.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        // --- Demonstração com Repositório de Produtos ---
        System.out.println("--- GERENCIANDO PRODUTOS ---");

        // 1. Criando um repositório para <Produto, UUID>
        IRepository<Produto, UUID> repoProdutos = new InMemoryRepository<>();

        // 2. Salvando produtos
        Produto note = new Produto("Notebook", new BigDecimal("5000"));
        Produto mouse = new Produto("Mouse", new BigDecimal("150"));
        repoProdutos.salvar(note);
        repoProdutos.salvar(mouse);
        System.out.println("Produtos salvos.");

        // 3. Listando todos
        List<Produto> todosProdutos = repoProdutos.listarTodos();
        System.out.println("Listando todos: " + todosProdutos);

        // 4. Buscando por ID
        Optional<Produto> produtoEncontrado = repoProdutos.buscarPorId(note.getId());
        System.out.println("Buscando por ID (" + note.getId() + "): " + produtoEncontrado.orElse(null));

        // 5. Removendo e listando novamente
        repoProdutos.remover(mouse.getId());
        System.out.println("Mouse removido. Lista atual: " + repoProdutos.listarTodos());

        // --- Demonstração com Repositório de Funcionários ---
        System.out.println("\n--- GERENCIANDO FUNCIONÁRIOS ---");
        
        // 1. Criando um repositório para <Funcionario, Long>
        IRepository<Funcionario, Long> repoFuncionarios = new InMemoryRepository<>();
        
        // 2. Salvando funcionários (de tipos diferentes)
        Funcionario gerente = new Gerente("Ana", new BigDecimal("10000"));
        Funcionario dev = new Desenvolvedor("João", new BigDecimal("7000"));
        repoFuncionarios.salvar(gerente);
        repoFuncionarios.salvar(dev);
        
        // 3. Listando todos
        System.out.println("Funcionários salvos: " + repoFuncionarios.listarTodos());

        // 4. Testando a exceção para ID não encontrado
        System.out.println("\n--- TESTANDO EXCEÇÕES ---");
        try {
            // Tentando remover um funcionário com um ID que não existe (ex: 999L)
            repoFuncionarios.remover(999L);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("SUCESSO: Exceção capturada como esperado! Mensagem: " + e.getMessage());
        }
    }
}