# Roulette Java

A command-line game of French roulette for one or more players, written in Java ("Codage du jeu de la roulette, uniquement sur la ligne de commande"). The game itself is in French.

## Status
Done. A 2017 project, revived in 2026: Gradle build on Java 21, bug fixes, JUnit 5 tests and CI.

## Quick start
Needs a JDK 21 or newer (Gradle downloads everything else).

```powershell
.\gradlew.bat installDist
.\build\install\roulette-java\bin\roulette-java.bat
```

Or run it through Gradle (`.\gradlew.bat run --console=plain -q`), or as a jar (`.\gradlew.bat jar`, then `java -jar build\libs\roulette-java.jar`).

## Usage
1. Enter the number of players. Each player starts with 100 chips.
2. Each player in turn picks a bet type, types its announce, picks an amount, and can place more bets.
3. The ball lands on a number from 0 to 36, the croupier pays the winners, and you choose whether to play another round.

| # | Bet (French) | Announce | Pays |
|---|---|---|---|
| 1 | Plein | one number, `0` to `36` | 35:1 |
| 2 | À cheval | two adjacent numbers, lowest first, `4-5` or `1-4` | 17:1 |
| 3 | Transversale pleine | a row of three, `1-3` | 11:1 |
| 4 | Carré | bottom-left and top-right of a square, `1-5` | 8:1 |
| 5 | Quatre premiers | 0, 1, 2 and 3 (press Enter) | 8:1 |
| 6 | Transversale simple | two rows, `1-6` | 5:1 |
| 7 | Colonne | `1`, `2` or `3` | 2:1 |
| 8 | Douzaine | `1` (1-12), `2` (13-24) or `3` (25-36) | 2:1 |
| 9 | Passe / Manque | `1` manque (1-18), `2` passe (19-36) | 1:1 |
| 10 | Chances simples | `1` manque, `2` passe, `3` rouge, `4` noir, `5` pair, `6` impair | 1:1 |
| 11 | Quitter le jeu | quits | |

A winning bet returns the stake plus the winnings, so 10 chips on a winning plein give back 360. Zero loses every bet that doesn't cover it. A player with no chips left skips their turn, and the game ends when every player is out of chips. Closing the input (Ctrl+Z then Enter on Windows, Ctrl+D elsewhere) also ends the game.

## Project structure
```
src/main/java/roulette/
  Main.java            game loop: players, bets, spin, payouts
  Croupier.java        all the croupier's messages, payout of the round
  Joueur.java          a player: chips, choices read from the console
  TableDeJeu.java      players and bets on the table, board layout and number sets
  Bille.java           the ball: draws 0-36 from an injected RandomGenerator
  Mise.java            base class of a bet: validation and payout
  Plein.java ... ChanceSimple.java   one class per bet type
  Outils.java          console input helpers
src/test/java/roulette/  JUnit 5 tests
build.gradle.kts         Gradle build (application, Spotless, JUnit)
.github/workflows/ci.yml CI: lint, test, build on Java 21
```

## Development
```powershell
.\gradlew.bat test            # JUnit 5 tests
.\gradlew.bat spotlessCheck   # formatting check (google-java-format)
.\gradlew.bat spotlessApply   # reformat the code
.\gradlew.bat build           # everything above, plus the jar
```

The tests cover the payout of every bet type, accepted and rejected announces for each bet, the wheel's range and determinism, the board geometry used for adjacency checks, the croupier's accounting and announcements, and full scripted rounds through `Main.jouer()` with a fixed wheel.

## Notes
- Originally an Eclipse project (Java 8, sources in `src/`, compiled classes committed in `bin/`), with no build tool and no tests. Fixed during the 2026 revival:
  - Winning bets only paid the multiplier and kept the stake, so a winning even-money bet gave just the stake back. Winners now get their stake back as well.
  - The ball only landed on 1 to 35. It now lands on 0 to 36, plein accepts 0, and 0 is announced without colour or parity.
  - Carré accepted announces like `2-4` and `3-5` that are not squares (they became the numbers 2, 3, 3, 4).
  - Input was read through a new reader every time, so piped input lost lines, and the end of input caused an endless loop. A number too large for an `int` in an announce crashed the game.
  - A player with no chips was asked forever for an amount they couldn't bet.
- Randomness is injected (`Bille(RandomGenerator)`, `Main.jouer(RandomGenerator)`) so tests are deterministic.
- `gradle/wrapper/gradle-wrapper.jar` is the official Gradle 9.9.3 wrapper jar (its SHA-256 matches the one Gradle publishes).
