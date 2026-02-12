# FELPSPlay - Jogo de Tabuleiro

**Disciplina:** Padrões de Projeto de Software   
**Professor:** José de Sousa Barros  
**Curso:** Sistemas para Internet - IFPB

O FELPSPlay é um jogo de tabuleiro digital, desenvolvido como projeto acadêmico para aplicação de padrões de projeto em Java. O objetivo do jogo é que jogadores avancem pelo tabuleiro, enfrentem desafios e acumulem pontos até o final do jogo.

## Regras do Jogo

- O jogo suporta de 2 a 4 jogadores.
- Cada jogador possui pontos e posição no tabuleiro.
- O tabuleiro possui casas de diferentes tipos:
    - **Casa Neutra:** não altera o estado do jogador
    - **Casa Bônus:** concede pontos adicionais
    - **Casa Penalidade:** reduz pontos ou faz perder turno
    - **Casa Desafio:** exige resposta a desafios (Matemática, Lógica, Programação, Geografia)
- O jogo termina quando um jogador chega ao final do tabuleiro ou ao atingir o limite de rodadas.

## Diagrama de Classes:

![Diagrama de Classes](Jogo disciplina de padrões de projeto.png)

## Padrões de Projeto Aplicados

### 1. Singleton
- **Onde:** `Logger`
- **Descrição:** Garante que exista apenas uma instância de `Logger` durante toda a execução, permitindo centralizar mensagens de log do jogo.
- **Por que usei:** Permite centralizar as mensagens de log do jogo em um único lugar sem precisar passar instâncias repetidamente pelo código.
- **Benefícios:** Facilita a manutenção e a consistência das mensagens de log.

### 2. Strategy
- **Onde:** Classes de `Casa` e `Desafio`.
- **Descrição:** Cada tipo de casa implementa a ação que deve executar sobre o jogador. Isso permite que o comportamento de cada casa seja alterado sem modificar a classe `Jogo`.
- **Por que usei:** Permite adicionar novos tipos de casas ou alterar comportamentos existentes sem impactar o fluxo do jogo.
- **Benefícios:** Facilita a manutenção e a expansão do jogo.

### 3. Factory Method
- **Onde:** `TabuleiroBuilder.gerarCasaAleatoria()` e `TabuleiroBuilder.gerarDesafioAleatorio()`
- **Descrição:** Cria instâncias de `Casa` e `Desafio` sem expor a lógica de instanciamento para o `Jogo`. Permite adicionar novos tipos de casas ou desafios sem modificar o código do jogo.
- **Por que usei:** Permite centralizar a lógica de criação de objetos complexos e torna o código mais modular, facilitando a manutenção e a expansão do jogo.
- **Benefícios:** Facilita a manutenção e a expansão do jogo.