package roulette;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PartieTest {
  @Test
  void unPleinGagnantRapporteTrenteSixFoisLaMise() {
    // 1 joueur, plein sur le 17, 10 jetons, pas d'autre mise, puis arrêter
    String entrees = Console.lignes("1", "1", "17", "10", "2", "2");
    String sortie = Console.executer(entrees, () -> Main.jouer(new HasardFixe(17)));

    assertTrue(sortie.contains("a misé 10 sur Plein soit le(s) numéro(s) [17]"), sortie);
    assertTrue(sortie.contains("Le numéro gagnant est le 17, impair, noir, manque."), sortie);
    assertTrue(sortie.contains("Il a gagné 360. Il a maintenant un total de 450 jetons"), sortie);
  }

  @Test
  void uneAnnonceInvalideEstRedemandee() {
    // plein sur le 40 (refusé) puis sur le 0; la bille tombe sur le 0
    String entrees = Console.lignes("1", "1", "40", "0", "10", "2", "2");
    String sortie = Console.executer(entrees, () -> Main.jouer(new HasardFixe(0)));

    assertTrue(sortie.contains("Numéros entrés non conformes"), sortie);
    assertTrue(sortie.contains("Le numéro gagnant est le 0."), sortie);
    assertTrue(sortie.contains("total de 450 jetons restants."), sortie);
  }

  @Test
  void laPartieSArreteQuandPlusPersonneNADeJetons() {
    // 1 joueur mise ses 100 jetons sur le 17, la bille tombe sur le 5
    String entrees = Console.lignes("1", "1", "17", "100");
    String sortie = Console.executer(entrees, () -> Main.jouer(new HasardFixe(5)));

    assertTrue(sortie.contains("total de 0 jetons restants."), sortie);
    assertTrue(sortie.contains("Plus aucun joueur n'a de jetons. La partie est terminée."));
    assertFalse(sortie.contains("Encore une mise?"), sortie);
  }
}
