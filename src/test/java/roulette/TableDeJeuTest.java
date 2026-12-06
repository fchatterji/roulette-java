package roulette;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

class TableDeJeuTest {
  private final TableDeJeu table = new TableDeJeu();

  @Test
  void getOffsetValueSeDeplaceSurLeTapis() {
    assertEquals(4, table.getOffsetValue(1, 0, 1));
    assertEquals(2, table.getOffsetValue(1, -1, 0));
    assertEquals(3, table.getOffsetValue(1, -2, 0));
    assertEquals(36, table.getOffsetValue(31, -2, 1));
  }

  @Test
  void getOffsetValueRenvoieMoinsUnHorsDuTapis() {
    assertEquals(-1, table.getOffsetValue(3, -1, 0));
    assertEquals(-1, table.getOffsetValue(34, 0, 1));
    assertEquals(-1, table.getOffsetValue(0, 0, 1));
  }

  @Test
  void colonnesEtDouzaines() {
    int[] premiereColonne = {1, 4, 7, 10, 13, 16, 19, 22, 25, 28, 31, 34};
    int[] troisiemeColonne = {3, 6, 9, 12, 15, 18, 21, 24, 27, 30, 33, 36};
    assertArrayEquals(premiereColonne, TableDeJeu.colonne(1));
    assertArrayEquals(troisiemeColonne, TableDeJeu.colonne(3));
    assertArrayEquals(IntStream.rangeClosed(13, 24).toArray(), TableDeJeu.douzaine(2));
  }

  @Test
  void chaqueNumeroEstRougeOuNoir() {
    for (int numero = 1; numero <= 36; numero++) {
      boolean rouge = Outils.contains(TableDeJeu.ROUGE, numero);
      boolean noir = Outils.contains(TableDeJeu.NOIR, numero);
      assertTrue(rouge != noir, "numéro " + numero);
    }
  }

  @Test
  void tousLesJoueursSontRuinesQuandPlusPersonneNADeJetons() {
    table.ajouterJoueurs(2);
    table.getJoueurs().get(0).setJetons(0);
    assertFalse(table.tousLesJoueursSontRuines());
    table.getJoueurs().get(1).setJetons(0);
    assertTrue(table.tousLesJoueursSontRuines());
  }
}
