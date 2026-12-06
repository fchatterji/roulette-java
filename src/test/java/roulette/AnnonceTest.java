package roulette;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class AnnonceTest {
  private final TableDeJeu table = new TableDeJeu();
  private final Croupier croupier = new Croupier();

  static Stream<Arguments> annoncesValides() {
    return Stream.of(
        Arguments.of(new Plein(), "0"),
        Arguments.of(new Plein(), "36"),
        Arguments.of(new ACheval(), "1-2"),
        Arguments.of(new ACheval(), "1-4"),
        Arguments.of(new ACheval(), "33-36"),
        Arguments.of(new ACheval(), "34-35"),
        Arguments.of(new TransversalePleine(), "1-3"),
        Arguments.of(new TransversalePleine(), "34-36"),
        Arguments.of(new Carre(), "1-5"),
        Arguments.of(new Carre(), "2-6"),
        Arguments.of(new Carre(), "32-36"),
        Arguments.of(new QuatrePremiers(), ""),
        Arguments.of(new TransversaleSimple(), "1-6"),
        Arguments.of(new TransversaleSimple(), "31-36"),
        Arguments.of(new Colonne(), "3"),
        Arguments.of(new Douzaine(), "1"),
        Arguments.of(new PasseManque(), "2"),
        Arguments.of(new ChanceSimple(), "6"));
  }

  static Stream<Arguments> annoncesMalFormees() {
    return Stream.of(
        Arguments.of(new Plein(), "abc"),
        Arguments.of(new Plein(), ""),
        Arguments.of(new Plein(), "-1"),
        Arguments.of(new ACheval(), "5"),
        Arguments.of(new Carre(), "1 - 5"),
        Arguments.of(new Colonne(), "12"),
        Arguments.of(new ChanceSimple(), "rouge"));
  }

  static Stream<Arguments> numerosNonConformes() {
    return Stream.of(
        Arguments.of(new Plein(), "37"),
        Arguments.of(new Plein(), "99999999999"),
        Arguments.of(new ACheval(), "2-1"),
        Arguments.of(new ACheval(), "3-4"),
        Arguments.of(new ACheval(), "1-3"),
        Arguments.of(new ACheval(), "0-1"),
        Arguments.of(new TransversalePleine(), "2-4"),
        Arguments.of(new TransversalePleine(), "1-4"),
        Arguments.of(new Carre(), "2-4"),
        Arguments.of(new Carre(), "3-5"),
        Arguments.of(new Carre(), "1-4"),
        Arguments.of(new TransversaleSimple(), "4-8"),
        Arguments.of(new TransversaleSimple(), "2-7"),
        Arguments.of(new Colonne(), "4"),
        Arguments.of(new Douzaine(), "0"),
        Arguments.of(new PasseManque(), "3"),
        Arguments.of(new ChanceSimple(), "7"));
  }

  @ParameterizedTest(name = "[{index}] annonce \"{1}\"")
  @MethodSource("annoncesValides")
  void accepteLesAnnoncesValides(Mise mise, String annonce) {
    assertTrue(croupier.annonceEstValide(mise, annonce, table));
  }

  @ParameterizedTest(name = "[{index}] annonce \"{1}\"")
  @MethodSource("annoncesMalFormees")
  void refuseLesAnnoncesMalFormees(Mise mise, String annonce) {
    assertFalse(croupier.annonceEstValide(mise, annonce, table));
    assertEquals("Annonce au mauvais format", mise.messageErreur);
  }

  @ParameterizedTest(name = "[{index}] annonce \"{1}\"")
  @MethodSource("numerosNonConformes")
  void refuseLesNumerosHorsDuTapisOuNonAdjacents(Mise mise, String annonce) {
    assertFalse(croupier.annonceEstValide(mise, annonce, table));
    assertEquals("Numéros entrés non conformes", mise.messageErreur);
  }
}
