<div align="center">

# 💎 DiamondCircle

**A multithreaded JavaFX board game simulation, written for the Programming Languages 2 course at the Faculty of Electrical Engineering, University of Banja Luka (2022).**

![Java](https://img.shields.io/badge/Java_17-ED8B00?logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX_17-007396?logo=java&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)

<img src="docs/screenshots/gameplay.png" alt="DiamondCircle game in progress" width="800">

</div>

## 🎲 The game

2 to 4 players race their figures along a spiral path across a square board (7×7 to 10×10). The game plays itself. You watch it, pause it, and inspect any figure or past game.

- **Figures:** each player gets 4 figures, each randomly one of three types:
  - **Regular** (*Obična*): moves normally.
  - **Hovering** (*Lebdeća*): floats over holes and can't fall in.
  - **Super-fast** (*Superbrza*): moves twice as far.
- **Cards:** every turn a card is drawn from the deck. A number card (2–6) moves the current figure that many fields. A **joker** opens new **holes** at random fields on the path.
- **Holes:** a figure that isn't hovering and ends its move on a hole falls in and is out of the game.
- **The ghost figure:** a background "ghost" scatters **diamonds** across the path every few seconds. Each diamond a figure collects adds +1 field to all its future moves.
- **End:** the game ends when every figure has either reached the end of the path or fallen into a hole.

## ✨ Features

- A live board with a game timer, the current card, and a move-by-move description.
- **Start / pause** (*Pokreni / Zaustavi*) at any time.
- The figure list turns **green** when a figure finishes and **red** when it falls.
- Click a figure to open a window showing **the exact path it has travelled**.
- Every game is saved as `IGRA<n>.txt` (each figure's colour, type, path and result). The **game history** window (*Pregled .txt fajlova*) lets you browse all past games.
- Players, board size and number of holes are configured in `Podesavanja.txt` and validated on start-up with custom exceptions.

## 🧵 How it works

The interesting part is the concurrency. Three threads run alongside the JavaFX UI thread:

| Thread | Role |
|---|---|
| **Game thread** | Picks a random player, draws a card, moves that player's next active figure field by field, and handles diamonds, holes and finishing. |
| **Ghost thread** | Every 5 seconds places 2–N diamonds on free path fields, then clears them. A `ReentrantLock` guards the shared diamond list. |
| **Timer thread** | Counts game time and pushes updates to the UI with `Platform.runLater`. |

All threads honour pause/resume and stop cleanly when the game ends, after which the result file is written.

```
src/main/java/org/unibl/etf/pj2/javaproject2022/
├── HelloApplication.java          entry point
├── PocetnaController.java         main board, game, ghost and timer threads
├── KretanjeFigura.java            "path travelled" window for one figure
├── PregledIgre.java               game history window
├── PodesavanjeIgreController.java config loading and validation
├── figure/                        Figura (abstract) + Obicna, Lebdeca, SuperBrza, Duh
└── Igraci/Igrac.java              player
```

## 📸 Screenshots

<table>
  <tr>
    <td width="50%"><img src="docs/screenshots/gameplay-2.png" alt="Early game with diamonds and holes"><br><sub>Early game: diamonds 💎, holes ⚫ and a moving figure</sub></td>
    <td width="50%"><img src="docs/screenshots/figure-path.png" alt="Path travelled by one figure"><br><sub>The path a single figure has travelled</sub></td>
  </tr>
  <tr>
    <td colspan="2" align="center"><img src="docs/screenshots/game-history.png" alt="Game history" width="50%"><br><sub>Game history: every finished game is saved and can be reopened</sub></td>
  </tr>
</table>

<sub>The UI is in Serbian, as required by the course.</sub>

## 🚀 Running it

Requires **JDK 17+** and **Maven**. Run it from the project root, because the config and result folders are resolved relative to it:

```bash
mvn clean javafx:run
```

Settings live in `src/main/resources/org/unibl/etf/pj2/javaproject2022/Podesavanja.txt`:

```
broj_igraca = 4          number of players (2–4)
velicina_matrice = 10    board size (7–10)
n=3                      holes opened by each joker
```
