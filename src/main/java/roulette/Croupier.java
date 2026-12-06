package roulette;

import java.util.Arrays;

public class Croupier {
  public void faitesVosJeux() {
    System.out.println("Mesdames et Messieurs, faites vos jeux!");
  }

  public void direAuJoueurDeMise(Joueur joueur) {
    System.out.println(joueur.getNom() + ", à votre tour!");
  }

  public void annoncerJoueurSansJetons(Joueur joueur) {
    System.out.println(joueur.getNom() + ", vous n'avez plus de jetons.");
  }

  public void expliquerChoixMise() {
    System.out.println("Vous avez le choix entre ces différentes options:");
    System.out.println("1: Plein (miser sur un chiffre)");
    System.out.println("2: A cheval (miser sur deux chiffres)");
    System.out.println("3: Transversale pleine (miser sur trois chiffres)");
    System.out.println("4: Carré (miser sur quatre chiffres)");
    System.out.println("5: Quatre premiers (miser sur les quatre premiers chiffres)");
    System.out.println("6: Transversale simple (miser sur six chiffres)");
    System.out.println("7: Colonne (miser sur douze chiffres)");
    System.out.println("8: Douzaines (miser sur douze chiffres)");
    System.out.println("9: Passe/Manque (miser sur la moitié des chiffres)");
    System.out.println("10: Chances simples (miser sur une couleur ou pair impair)");
    System.out.println("11: Quitter le jeu");
    System.out.print("> ");
  }

  public void expliquerReglesMise(Mise mise) {
    // afficher les règles d'une mise
    System.out.println(mise.getExplication());
    System.out.print("> ");
  }

  public boolean annonceEstValide(Mise mise, String annonce, TableDeJeu tableDeJeu) {
    // vérifier si une annonce est valide
    mise.estValide(annonce, tableDeJeu);
    return mise.estValide;
  }

  public void critiquerGentillementLeJoueur(Mise mise) {
    // le croupier est toujours de bonne humeur
    System.out.println(mise.messageErreur);
    System.out.println(
        "Le système d'annonce n'est pas très intuitif, je vous l'accorde. "
            + "Ces numéros ne sont pas valides. Essayez encore :-)");
    System.out.print("> ");
  }

  public void demanderSiLeJoueurVeutContinuerDeMiser() {
    System.out.println("Encore une mise?");
    System.out.println("1: oui");
    System.out.println("2: non");
    System.out.print("> ");
  }

  public void lesJeuxSontFaits() {
    System.out.println("Les jeux sont faits.");
  }

  public void rienNeVaPlus() {
    System.out.println("Rien ne va plus.");
  }

  public void expliquerChoixMontant(Joueur joueur) {
    System.out.println(
        joueur.getNom() + ", vous devez maintenant choisir le montant que vous allez miser.");
    System.out.println("Pour rappel, il vous reste " + joueur.getJetons() + ".");
    System.out.print("> ");
  }

  public void annoncerNumeroGagnant(int numeroGagnant) {
    // à partir d'un numéro gagnant, annoncer sa parité, sa couleur, et s'il
    // est passe ou manque (le zéro n'est rien de tout cela)
    if (numeroGagnant == 0) {
      System.out.println("Le numéro gagnant est le 0.");
      return;
    }
    String parite = Outils.contains(TableDeJeu.PAIRS, numeroGagnant) ? "pair" : "impair";
    String couleur = Outils.contains(TableDeJeu.ROUGE, numeroGagnant) ? "rouge" : "noir";
    String passeManque = Outils.contains(TableDeJeu.PASSE, numeroGagnant) ? "passe" : "manque";
    String description = String.join(", ", parite, couleur, passeManque);
    System.out.println("Le numéro gagnant est le " + numeroGagnant + ", " + description + ".");
  }

  public void calculerEtAnnoncerGains(TableDeJeu tableDeJeu, int numeroGagnant) {
    // pour chaque joueur, calculer les gains, puis les annoncer
    for (Joueur joueur : tableDeJeu.getJoueurs()) {
      int gainTotal = 0;
      int miseTotale = 0;
      for (Mise mise : tableDeJeu.getMises()) {
        if (mise.getNomJoueur().equals(joueur.getNom())) {
          gainTotal += mise.calculerGain(numeroGagnant);
          miseTotale += mise.getMontant();
        }
      }
      int jetons = joueur.getJetons() + gainTotal;
      joueur.setJetons(jetons);
      System.out.print(joueur.getNom() + ", a misé " + miseTotale + ". Il a gagné " + gainTotal);
      System.out.println(". Il a maintenant un total de " + jetons + " jetons restants.");
    }
  }

  public void annoncerMise(TableDeJeu tableDeJeu) {
    // annoncer toutes les mises en cours
    for (Mise mise : tableDeJeu.getMises()) {
      String numeros = Arrays.toString(mise.getNumeros());
      System.out.print(mise.getNomJoueur() + " a misé " + mise.getMontant());
      System.out.println(" sur " + mise.getTypeMise() + " soit le(s) numéro(s) " + numeros);
    }
  }

  public void continuerAJouer() {
    System.out.println("Voulez-vous continuer à jouer?");
    System.out.println("1: oui");
    System.out.println("2: non");
    System.out.print("> ");
  }

  public void annoncerFinDePartie() {
    System.out.println("Plus aucun joueur n'a de jetons. La partie est terminée.");
  }

  public void supprimerMises(TableDeJeu tableDeJeu) {
    tableDeJeu.supprimerMises();
  }
}
