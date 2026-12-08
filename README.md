# ♟️ Xadrez em Java | Java Chess

[Português](#portugues) · [English](#english)

<a id="portugues"></a>

## Português

Jogo de xadrez desenvolvido em Java, com interface gráfica feita em Swing e AWT. A partida acontece entre duas pessoas no mesmo computador, com as peças movimentadas pelo mouse.

O projeto reúne conceitos de programação orientada a objetos, tratamento de eventos, renderização 2D e lógica de jogos.


### Funcionalidades

- Tabuleiro 8×8 com as peças na posição inicial.
- Movimentação por arrastar e soltar.
- Alternância de turnos entre brancas e pretas.
- Regras de movimento específicas para cada tipo de peça e captura de adversários.
- Simulação de jogadas e retorno à posição anterior quando o movimento é considerado inválido.
- Indicação visual de turno e xeque.
- Promoção de peões com escolha entre dama, torre, bispo e cavalo.
- Lógica inicial de roque, captura *en passant*, xeque-mate e empate por afogamento.

### Tecnologias

- **Java** — lógica da partida e modelagem das peças.
- **Swing e AWT** — janela, desenho do tabuleiro e eventos do mouse.
- **ImageIO** — carregamento das imagens das peças.

O projeto utiliza apenas bibliotecas da plataforma Java, sem dependências externas ou configuração de Maven/Gradle.

### Como executar

Você precisa de um **JDK 8 ou superior** e de um ambiente com interface gráfica. Para executar pelo terminal, os comandos `java` e `javac` devem estar disponíveis no `PATH`.

#### Pelo IntelliJ IDEA

1. Abra a pasta do projeto no IntelliJ IDEA.
2. Configure um JDK em **File → Project Structure → Project SDK**.
3. Confira se `src` está marcada como **Sources Root** e `res` como **Resources Root**.
4. Execute o método `main` de `src/main/Main.java`.

#### Pelo terminal

Na pasta raiz do projeto, compile os arquivos:

```sh
javac -encoding UTF-8 -d out src/main/*.java src/piece/*.java
```

No **Windows** (PowerShell ou CMD):

```powershell
java -cp "out;res" main.Main
```

No **Linux ou macOS**:

```sh
java -cp "out:res" main.Main
```

A pasta `res` precisa estar no classpath para que as imagens das peças sejam carregadas.

### Como jogar

1. As brancas começam a partida.
2. Clique e segure uma peça da cor que está na vez.
3. Arraste até a casa desejada e solte para tentar confirmar o movimento.
4. Quando um peão alcançar a última fileira, clique em uma das peças exibidas à direita para escolher a promoção.

O painel lateral mostra a vez de cada jogador e os avisos de xeque. Os textos da interface estão em inglês. Para iniciar outra partida, feche e abra o jogo novamente.

### Estrutura do projeto

```text
Chess/
├── src/
│   ├── main/
│   │   ├── Main.java       # Inicialização da janela
│   │   ├── GamePanel.java  # Loop, estado e renderização da partida
│   │   ├── Board.java      # Desenho do tabuleiro
│   │   ├── Mouse.java      # Eventos do mouse
│   │   └── Type.java       # Tipos de peças
│   └── piece/
│       ├── piece.java      # Classe base das peças
│       └── ...             # Peão, torre, cavalo, bispo, dama e rei
├── res/
│   └── piece/              # Imagens PNG das peças
├── Chess.iml               # Configuração do módulo no IntelliJ IDEA
└── README.md
```

### Estado atual e limitações

As regras ainda estão em evolução: a validação do roque e a detecção de xeque-mate precisam de revisão. A detecção de afogamento atualmente considera apenas posições em que o adversário possui somente o rei. Outras condições de empate, como repetição de posição, regra dos cinquenta lances e material insuficiente, ainda não são tratadas.

O modo atual é local para dois jogadores. Não há adversário controlado pelo computador, modo online ou salvamento de partidas.

---

<a id="english"></a>

## English

A chess game developed in Java, with a graphical interface built using Swing and AWT. Two players share the same computer and move the pieces with the mouse.

The project brings together object-oriented programming, event handling, 2D rendering, and game logic.

### Features

- An 8×8 board with the standard starting position.
- Drag-and-drop piece movement.
- Alternating turns between White and Black.
- Movement rules for each piece type and opponent piece captures.
- Move simulation and position rollback when a move is considered invalid.
- Visual turn and check indicators.
- Pawn promotion with a choice of queen, rook, bishop, or knight.
- Initial logic for castling, *en passant*, checkmate, and stalemate.

### Technologies

- **Java** — game logic and piece modeling.
- **Swing and AWT** — window, board rendering, and mouse events.
- **ImageIO** — loading piece images.

The project uses only Java platform libraries, with no external dependencies or Maven/Gradle configuration.

### Running the game

You need **JDK 8 or later** and a graphical desktop environment. To run the game from a terminal, `java` and `javac` must be available on your `PATH`.

#### Using IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA.
2. Configure a JDK under **File → Project Structure → Project SDK**.
3. Make sure `src` is marked as **Sources Root** and `res` as **Resources Root**.
4. Run the `main` method in `src/main/Main.java`.

#### Using a terminal

From the project root, compile the source files:

```sh
javac -encoding UTF-8 -d out src/main/*.java src/piece/*.java
```

On **Windows** (PowerShell or CMD):

```powershell
java -cp "out;res" main.Main
```

On **Linux or macOS**:

```sh
java -cp "out:res" main.Main
```

The `res` folder must be on the classpath so the piece images can be loaded.

### How to play

1. White moves first.
2. Click and hold a piece belonging to the player whose turn it is.
3. Drag it to the desired square and release to attempt the move.
4. When a pawn reaches the last rank, click one of the pieces displayed on the right to choose its promotion.

The side panel displays each player's turn and check warnings. The interface text is in English. To start another game, close and reopen the application.

### Project structure

```text
Chess/
├── src/
│   ├── main/
│   │   ├── Main.java       # Window initialization
│   │   ├── GamePanel.java  # Game loop, state, and rendering
│   │   ├── Board.java      # Board rendering
│   │   ├── Mouse.java      # Mouse events
│   │   └── Type.java       # Piece types
│   └── piece/
│       ├── piece.java      # Base piece class
│       └── ...             # Pawn, rook, knight, bishop, queen, and king
├── res/
│   └── piece/              # PNG piece images
├── Chess.iml               # IntelliJ IDEA module configuration
└── README.md
```

### Current state and limitations

The rules are still evolving: castling validation and checkmate detection need further review. Stalemate detection currently only considers positions where the opponent has a lone king. Other draw conditions, such as repetition, the fifty-move rule, and insufficient material, are not yet handled.

The current mode supports two local players. There is no computer opponent, online mode, or game saving.
