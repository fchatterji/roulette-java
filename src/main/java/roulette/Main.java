package roulette;

import java.util.Random;
import java.util.random.RandomGenerator;

public class Main {
  public static void main(String[] args) {
    jouer(new Random());
  }

  static void jouer(RandomGenerator hasard) {
    // déroule une partie; le hasard est injecté pour que les tests soient déterministes

    // mise en place de la partie: instantiation de la table de jeu et du croupier
    TableDeJeu tableDeJeu = new TableDeJeu();
    Croupier croupier = new Croupier();

    // choix et validation du nombre de joueurs
    System.out.println("Avant de commencer la partie, veuillez entrer un nombre de joueurs.");
    System.out.print("> ");
    tableDeJeu.ajouterJoueurs(Outils.readPositiveInteger());

    // while qui continue tant que le jeu n'est pas terminé
    boolean jeuTermine = false;
    while (!jeuTermine) {
      croupier.faitesVosJeux();
      for (Joueur joueur : tableDeJeu.getJoueurs()) {
        if (joueur.getJetons() == 0) {
          croupier.annoncerJoueurSansJetons(joueur);
        } else {
          faireMiser(joueur, croupier, tableDeJeu);
        }
      }

      // le croupier annonce les mises
      croupier.lesJeuxSontFaits();
      croupier.annoncerMise(tableDeJeu);
      croupier.rienNeVaPlus();

      // la bille est lancée
      int numeroGagnant = new Bille(hasard).getNumeroGagnant();

      // le croupier annonce les résultats et les gains, puis efface les mises
      croupier.annoncerNumeroGagnant(numeroGagnant);
      croupier.calculerEtAnnoncerGains(tableDeJeu, numeroGagnant);
      croupier.supprimerMises(tableDeJeu);

      if (tableDeJeu.tousLesJoueursSontRuines()) {
        croupier.annoncerFinDePartie();
        jeuTermine = true;
      } else {
        // le croupier demande si le jeu doit continuer
        croupier.continuerAJouer();
        jeuTermine = Outils.readInteger(new int[] {1, 2}) == 2;
      }
    }
  }

  private static void faireMiser(Joueur joueur, Croupier croupier, TableDeJeu tableDeJeu) {
    // le joueur mise autant de fois qu'il le souhaite, tant qu'il a des jetons
    croupier.direAuJoueurDeMise(joueur);
    boolean misesTerminees = false;
    while (!misesTerminees) {
      // le joueur choisit un type de mise
      croupier.expliquerChoixMise();
      Mise mise = joueur.choisirTypeMise();

      tableDeJeu.afficherPlateauDeJeu();
      croupier.expliquerReglesMise(mise);

      // le joueur choisit une annonce (soit les numéros qu'il mise)
      while (!croupier.annonceEstValide(mise, joueur.choisirAnnonce(), tableDeJeu)) {
        croupier.critiquerGentillementLeJoueur(mise);
      }

      // choix du montant: le joueur mise et "pose" ses jetons sur la table
      croupier.expliquerChoixMontant(joueur);
      int montant = joueur.choisirMontantMise();
      joueur.miser(montant);
      tableDeJeu.ajouterMise(mise, montant, joueur.getNom());

      // le croupier demande si le joueur veut continuer à miser
      if (joueur.getJetons() == 0) {
        misesTerminees = true;
      } else {
        croupier.demanderSiLeJoueurVeutContinuerDeMiser();
        misesTerminees = !joueur.veutContinuerDeMiser();
      }
    }
  }
}
