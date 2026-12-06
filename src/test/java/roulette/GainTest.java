package roulette;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class GainTest {
  private final TableDeJeu table = new TableDeJeu();

  static Stream<Arguments> misesGagnantes() {
    // mise, annonce, un numéro gagnant pour cette annonce, multiplicateur de gain
    return Stream.of(
        Arguments.of(new Plein(), "17", 17, 35),
        Arguments.of(new Plein(), "0", 0, 35),
        Arguments.of(new ACheval(), "17-18", 18, 17),
        Arguments.of(new TransversalePleine(), "16-18", 16, 11),
        Arguments.of(new Carre(), "17-21", 20, 8),
        Arguments.of(new QuatrePremiers(), "", 0, 8),
        Arguments.of(new TransversaleSimple(), "13-18", 15, 5),
        Arguments.of(new Colonne(), "2", 35, 2),
        Arguments.of(new Douzaine(), "3", 36, 2),
        Arguments.of(new PasseManque(), "1", 18, 1),
        Arguments.of(new ChanceSimple(), "3", 1, 1));
  }

  @ParameterizedTest(name = "[{index}] annonce \"{1}\" gagnante sur {2}")
  @MethodSource("misesGagnantes")
  void rapporteLaMisePlusLeGain(Mise mise, String annonce, int numero, int multiplicateur) {
    miser(mise, annonce, 10);
    assertEquals((multiplicateur + 1) * 10, mise.calculerGain(numero));
  }

  @Test
  void uneMisePerdanteNeRapporteRien() {
    assertEquals(0, miser(new Plein(), "17", 10).calculerGain(18));
    assertEquals(0, miser(new Carre(), "17-21", 10).calculerGain(19));
    assertEquals(0, miser(new Douzaine(), "1", 10).calculerGain(13));
  }

  @Test
  void leZeroFaitPerdreLesMisesQuiNeLeCouvrentPas() {
    assertEquals(0, miser(new ChanceSimple(), "6", 10).calculerGain(0));
    assertEquals(0, miser(new PasseManque(), "1", 10).calculerGain(0));
    assertEquals(0, miser(new Colonne(), "1", 10).calculerGain(0));
  }

  private Mise miser(Mise mise, String annonce, int montant) {
    assertTrue(new Croupier().annonceEstValide(mise, annonce, table), annonce);
    table.ajouterMise(mise, montant, "Joueur n°1");
    return mise;
  }
}
