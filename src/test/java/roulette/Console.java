package roulette;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Simule la console: fournit les réponses du joueur et capture l'affichage. */
final class Console {
  private Console() {}

  static String lignes(String... lignes) {
    return String.join("\n", lignes) + "\n";
  }

  static String executer(String entrees, Runnable action) {
    Outils.lireDepuis(new ByteArrayInputStream(entrees.getBytes(StandardCharsets.UTF_8)));
    PrintStream sortieOrigine = System.out;
    ByteArrayOutputStream sortie = new ByteArrayOutputStream();
    System.setOut(new PrintStream(sortie, true, StandardCharsets.UTF_8));
    try {
      action.run();
    } finally {
      System.setOut(sortieOrigine);
    }
    return sortie.toString(StandardCharsets.UTF_8);
  }
}
