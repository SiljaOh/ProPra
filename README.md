# TicTacToe in Java (with JavaFX GUI)

This was the warm-up assignment of the **programming lab (Programmierpraktikum) of the Bioinformatics programme at LMU Munich & TUM**, winter semester 2025/26. It was developed and graded through CI on the **LMU GitLab**, and this repository is the GitHub copy.

It led into the main project of the course, an Othello engine with a bitboard move generator and a negamax AI: **[othello-ai](https://github.com/SiljaOh/othello-ai)**.

## What it does

- **Game model** (`TicTacToe.java`): a board of any size `n × n` (built on the course's `BasicBoard`). It validates moves, enforces turn order and detects wins on rows, columns and both diagonals, as well as draws.
- **JavaFX GUI** (`gui/MyWindow.java`): click to play against a simple computer opponent, with status messages for your turn, a win or a draw.
- **Tests:** the course's JUnit suite checks the model on the default 3 × 3 board and on variable board sizes.

## Run it

```bash
mvn test                                        # course test suite
mvn javafx:run                                  # or run de.lmu.bio.ifi.gui.MyWindow from your IDE
```

## Structure

```
src/main/java/de/lmu/bio/ifi/
├── TicTacToe.java          game model (n × n)
├── AI.java                 computer opponent
├── gui/MyWindow.java       JavaFX GUI
└── basicpackage/           course base classes
src/test/                   course test suite (default and variable board sizes)
```

## Author

**Silja Ohlsen**, B.Sc. Bioinformatics, TU Munich & LMU Munich
