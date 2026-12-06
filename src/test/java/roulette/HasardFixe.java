package roulette;

import java.util.random.RandomGenerator;

/** Générateur qui fait toujours tomber la bille sur le même numéro. */
final class HasardFixe implements RandomGenerator {
  private final int numero;

  HasardFixe(int numero) {
    this.numero = numero;
  }

  @Override
  public int nextInt(int origin, int bound) {
    return numero;
  }

  @Override
  public long nextLong() {
    throw new UnsupportedOperationException("seul nextInt(origin, bound) est utilisé");
  }
}
