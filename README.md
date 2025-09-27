# Lista de Tarefas 7 - Java Orientado a Objetos

Este repositório contém a solução para a Lista de Tarefas 7, focada em conceitos fundamentais e avançados da Programação Orientada a Objetos (POO) com Java. Cada exercício está contido em seu próprio pacote para facilitar a navegação e a correção.

---

## 🚀 Conceitos Abordados

O projeto aborda de forma prática os principais pilares e padrões da POO, evoluindo em complexidade a cada exercício:

* [cite_start]**Exercício 1: Encapsulamento (Classe Produto)** [cite: 4]
    * Implementação de uma classe com atributos privados, getters, setters e validações para garantir a integridade do objeto.

* [cite_start]**Exercício 2: Encapsulamento com Validação de Regra (Desconto)** [cite: 9]
    * Extensão de uma classe existente com novas regras de negócio e tratamento de exceções.

* [cite_start]**Exercício 3: Herança (Hierarquia de Funcionários)** [cite: 12]
    * Criação de uma hierarquia de classes com uma classe base e subclasses que herdam e sobrescrevem comportamentos.

* [cite_start]**Exercício 4: Polimorfismo com Interface (IMeioTransporte)** [cite: 16]
    * Uso de interfaces para definir um contrato e implementar o polimorfismo, permitindo que objetos de diferentes classes respondam à mesma mensagem.

* [cite_start]**Exercício 5: Abstração (Sistema de Pagamentos)** [cite: 19]
    * Uso de classes abstratas para modelar um conceito (Forma de Pagamento) e forçar a implementação de métodos específicos nas subclasses.

* [cite_start]**Exercício 6: Imutabilidade e Objetos de Valor (Carrinho de Compras)** [cite: 23]
    * Desenvolvimento de classes imutáveis cujo estado não pode ser alterado, onde cada operação retorna uma nova instância do objeto.

* [cite_start]**Exercício 7: Generics (Repositório Genérico em Memória)** [cite: 28]
    * Criação de um repositório genérico capaz de gerenciar qualquer tipo de entidade, promovendo a reutilização de código.

* [cite_start]**Exercício 8: Padrão Strategy (Cálculo de Frete com Lambdas)** [cite: 32]
    * Implementação do padrão de design Strategy para permitir a troca de algoritmos em tempo de execução, com uso de expressões lambda para uma abordagem moderna.

---

## 📂 Estrutura do Projeto

O código-fonte está organizado na seguinte estrutura de pacotes:

```
src/main/java/
└── br/com/codifica/
    ├── exercicio1/
    ├── exercicio2/
    ├── exercicio3/
    ├── exercicio4/
    ├── exercicio5/
    ├── exercicio6/
    ├── exercicio7/
    └── exercicio8/
```

Cada pacote `exercicioX` contém a solução completa para o respectivo exercício, incluindo uma classe `Main.java` para demonstração.

---

## 🛠️ Como Executar

### Pré-requisitos

* **Java JDK 21** ou superior.
* **Apache Maven** instalado e configurado no PATH do sistema.
* Uma IDE de sua preferência (recomendado: IntelliJ IDEA ou VS Code com o Extension Pack for Java).

### Executando pela IDE (Recomendado)

1.  Clone este repositório: `git clone https://github.com/lucassenacode/Full-Stack-Jr-2025-MaisPrati-7-Java-OO.git`
2.  Abra a pasta do projeto na sua IDE. Ela deve reconhecer o arquivo `pom.xml` e configurar o projeto como um projeto Maven.
3.  Para executar um exercício específico, navegue até o seu arquivo `Main.java`. Por exemplo: `src/main/java/br/com/codifica/exercicio1/Main.java`.
4.  Clique com o botão direito no arquivo e selecione "Run" ou use o atalho de execução da sua IDE.

### Executando pelo Terminal (com Maven)

1.  Clone o repositório e navegue até a pasta raiz do projeto pelo terminal.
2.  Compile o projeto:
    ```bash
    mvn compile
    ```
3.  Execute o `Main` do exercício desejado. Você deve fornecer o caminho completo da classe. Substitua `exercicioX` pelo número do exercício que deseja rodar.

    **Exemplo para rodar o Exercício 1:**
    ```bash
    mvn exec:java -Dexec.mainClass="br.com.codifica.exercicio1.Main"
    ```

    **Exemplo para rodar o Exercício 8:**
    ```bash
    mvn exec:java -Dexec.mainClass="br.com.codifica.exercicio8.Main"
    ```

---

## 👨‍💻 Autor

* **Lucas Sena** - [lucassenacode](https://github.com/lucassenacode)