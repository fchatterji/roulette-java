package roulette;

import java.util.random.RandomGenerator;

public class Bille {
  // Classe qui représente la bille du jeu de la roulette, avec le numéro gagnant
  // sur lequel elle s'arrête (de 0 à 36)
  static final int NUMERO_MIN = 0;
  static final int NUMERO_MAX = 36;

  private final int numeroGagnant;

  public Bille(RandomGenerator hasard) {
    // le hasard est injecté pour que les tests soient déterministes
    this.numeroGagnant = hasard.nextInt(NUMERO_MIN, NUMERO_MAX + 1);
  }

  public int getNumeroGagnant() {
    // retourne le numéro gagnant
    return numeroGagnant;
  }
}
