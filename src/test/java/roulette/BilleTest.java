package roulette;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

class BilleTest {
  @Test
  void laBilleTombeSurLeNumeroTireParLeHasard() {
    assertEquals(17, new Bille(new HasardFixe(17)).getNumeroGagnant());
  }

  @Test
  void unMemeHasardDonneLesMemesNumeros() {
    Random premier = new Random(42);
    Random second = new Random(42);
    for (int i = 0; i < 100; i++) {
      assertEquals(new Bille(premier).getNumeroGagnant(), new Bille(second).getNumeroGagnant());
    }
  }

  @Test
  void laBilleCouvreTousLesNumerosDeZeroATrenteSix() {
    Random hasard = new Random(1);
    Set<Integer> numeros = new HashSet<>();
    for (int i = 0; i < 10_000; i++) {
      numeros.add(new Bille(hasard).getNumeroGagnant());
    }
    assertEquals(IntStream.rangeClosed(0, 36).boxed().collect(Collectors.toSet()), numeros);
  }
}
