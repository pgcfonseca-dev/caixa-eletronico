# Caixa Eletrônico em Java

Simulação de um caixa eletrônico (ATM) via terminal, desenvolvida em Java como atividade prática para reforçar conceitos de estruturas de repetição, condicionais, validação de entradas e manipulação de dados com o usuário.

## Funcionalidades

- **Consultar saldo** – exibe o saldo atual formatado em reais (R$ 0,00)
- **Depositar dinheiro** – adiciona valores ao saldo, com validação contra valores negativos ou zerados
- **Sacar dinheiro** – realiza saques com verificação de saldo suficiente
- **Sair** – encerra a execução do programa

O programa utiliza um menu interativo dentro de um laço `while`, mantendo a execução ativa até que o usuário escolha a opção de saída.

## Regras de Validação

- Valores de depósito ou saque iguais a zero ou negativos são rejeitados
- Tentativas de saque acima do saldo disponível exibem a mensagem `Saldo insuficiente`
- Opções inválidas no menu exibem mensagem de erro e retornam ao menu principal

## Tecnologias

- Java
- Classe `Scanner` para entrada de dados via terminal

## Como Executar

```bash
javac CaixaEletronico.java
java CaixaEletronico
```

## Objetivo da Atividade

Este projeto foi desenvolvido com fins didáticos, praticando:

- Estruturas de repetição (`while`)
- Estruturas condicionais (`if/else`, `switch`)
- Validação de dados de entrada
- Boas práticas de organização de código em Java

---

Sinta-se à vontade para contribuir com melhorias ou sugestões!
