package roulette;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CroupierTest {
  private final TableDeJeu table = new TableDeJeu();
  private final Croupier croupier = new Croupier();

  @Test
  void crediteChaqueJoueurDeSesGains() {
    Joueur alice = new Joueur("Alice");
    Joueur bob = new Joueur("Bob");
    table.ajouterJoueur(alice);
    table.ajouterJoueur(bob);
    miser(alice, new Plein(), "17", 10);
    miser(bob, new ChanceSimple(), "3", 20);

    String annonce = Console.executer("", () -> croupier.calculerEtAnnoncerGains(table, 17));

    assertEquals(450, alice.getJetons());
    assertEquals(80, bob.getJetons());
    assertTrue(annonce.contains("Alice, a misé 10. Il a gagné 360."), annonce);
  }

  @Test
  void annonceLeNumeroGagnant() {
    assertEquals("Le numéro gagnant est le 17, impair, noir, manque.", annonce(17));
    assertEquals("Le numéro gagnant est le 36, pair, rouge, passe.", annonce(36));
    assertEquals("Le numéro gagnant est le 0.", annonce(0));
  }

  private String annonce(int numeroGagnant) {
    return Console.executer("", () -> croupier.annoncerNumeroGagnant(numeroGagnant)).strip();
  }

  private void miser(Joueur joueur, Mise mise, String annonce, int montant) {
    assertTrue(croupier.annonceEstValide(mise, annonce, table));
    joueur.miser(montant);
    // nom recopié: le croupier doit comparer les noms avec equals, pas ==
    table.ajouterMise(mise, montant, new String(joueur.getNom()));
  }
}
