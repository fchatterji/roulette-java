package roulette;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.util.stream.IntStream;

public class Outils {
  /*
   * Comporte quelques fonctions utilitaires pour lire l'input de
   * l'utilisateur et travailler avec des arrays
   */

  // un seul lecteur pour toute la partie: en recréer un à chaque lecture
  // perdrait les lignes déjà mises en mémoire tampon (entrée redirigée)
  private static BufferedReader entree = new BufferedReader(new InputStreamReader(System.in));

  private Outils() {}

  static void lireDepuis(InputStream source) {
    // change la source des entrées de l'utilisateur (utilisé par les tests)
    entree = new BufferedReader(new InputStreamReader(source));
  }

  public static String readString() {
    // retourne une ligne entrée par l'utilisateur
    return lireLigne();
  }

  static int readInteger(int[] possibleValues) {
    // retourne un int entré par l'utilisateur
    // message d'erreur si ce n'est pas un int, et si l'int n'est pas dans
    // la liste des valeurs possibles entrées en paramètre
    while (true) {
      Integer result = lireEntier();
      if (result == null) {
        continue;
      }
      if (!contains(possibleValues, result)) {
        refuser("Ce numéro n'est pas autorisé.");
        continue;
      }
      return result;
    }
  }

  static int readPositiveInteger() {
    // retourne un int strictement positif entré par l'utilisateur
    return readPositiveIntegerWithUpperBound(Integer.MAX_VALUE);
  }

  static int readPositiveIntegerWithUpperBound(int max) {
    // retourne un int entré par l'utilisateur
    // message d'erreur si ce n'est pas un int, si l'int n'est pas positif,
    // et si l'int est supérieur à la valeur max entrée en paramètre
    while (true) {
      Integer result = lireEntier();
      if (result == null) {
        continue;
      }
      if (result <= 0) {
        refuser("Ce numéro n'est pas autorisé.");
      } else if (result > max) {
        refuser("Le numéro dépasse le montant maximum autorisés.");
      } else {
        return result;
      }
    }
  }

  static boolean contains(int[] array, int numero) {
    // vérifie si un array d'int contient un int particulier
    return IntStream.of(array).anyMatch(x -> x == numero);
  }

  private static Integer lireEntier() {
    // retourne l'entier entré par l'utilisateur, ou null s'il n'est pas valide
    try {
      return Integer.parseInt(lireLigne());
    } catch (NumberFormatException e) {
      refuser("Vous devez entrer un numéro au bon format.");
      return null;
    }
  }

  private static String lireLigne() {
    // lit une ligne; si l'entrée est fermée (fin de fichier, Ctrl+D), la
    // partie s'arrête proprement au lieu de boucler indéfiniment
    String ligne;
    try {
      ligne = entree.readLine();
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
    if (ligne == null) {
      System.out.println();
      System.out.println("La partie est terminée.");
      System.exit(0);
    }
    return ligne;
  }

  private static void refuser(String message) {
    System.out.println(message);
    System.out.print("> ");
  }
}
