# Roulette Java

Command-line French roulette game for one or more players. Java 21, Gradle 9 (wrapper), JUnit 5, Spotless with google-java-format. All game text and identifiers are in French.

## Commands
- Install: nothing beyond a JDK 21+; the Gradle wrapper fetches Gradle and dependencies.
- Run: `.\gradlew.bat installDist` then `.\build\install\roulette-java\bin\roulette-java.bat` (interactive, reads stdin). `.\gradlew.bat run --console=plain -q` also works. No server, no browser.
- Test: `.\gradlew.bat test`
- Lint / format: `.\gradlew.bat spotlessCheck` / `.\gradlew.bat spotlessApply`
- Build: `.\gradlew.bat build` (lint + tests + jar in `build/libs/`)

## Architecture
- `Main.jouer(RandomGenerator)` runs the game loop: read the number of players, let each player with chips bet (`faireMiser`), spin `Bille`, let `Croupier` announce and pay, clear bets, ask whether to continue. `Main.main` passes `new Random()`.
- `Mise` is the abstract bet: subclasses (`Plein`, `ACheval`, `TransversalePleine`, `Carre`, `QuatrePremiers`, `TransversaleSimple`, `Colonne`, `Douzaine`, `PasseManque`, `ChanceSimple`) define the payout multiplier, the help text, announce parsing (`setNumerosMises`) and validation (`validerAnnonce` for format, `validerNumerosMises` for board rules). `Mise.estValide` runs both and sets `estValide`/`messageErreur`. `calculerGain` returns `(multiplier + 1) * stake` on a win (stake already deducted when betting).
- `TableDeJeu` holds players and bets, the board grid used for adjacency checks (`getOffsetValue(number, rowOffset, columnOffset)`, -1 off the board), the shared number sets (`MANQUE`, `PASSE`, `ROUGE`, `NOIR`, `PAIRS`, `IMPAIRS`, `colonne(n)`, `douzaine(n)`) and the board display.
- `Croupier` prints every message and computes each player's winnings. `Joueur` reads the player's choices. `Outils` reads console input through one shared reader; tests swap it with `Outils.lireDepuis(InputStream)`.

## Conventions
- google-java-format style (2-space indent, 100 columns); run `spotlessApply` before committing.
- Keep French names and French user-facing text; comments are French `//` comments.
- Inject randomness (`RandomGenerator`) rather than calling `Math.random()`; tests use `HasardFixe` (fixed number) or a seeded `Random`.
- Tests in `src/test/java/roulette`; `Console.executer(entrees, action)` scripts stdin and captures stdout for game-level tests.

## Rules
- Keep the game's behaviour and French text unless asked; the payout rules are covered by `GainTest`.
- Tests must never reach end of input or menu option 11: both call `System.exit` and would kill the test JVM.
- Public repo: no secrets or personal data. Never commit `build/`, `.gradle/` or IDE files.
- Default branch is `master`: commit on it and push. No force-push.
