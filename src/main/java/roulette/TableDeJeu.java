package roulette;

import java.util.ArrayList;
import java.util.stream.IntStream;

public class TableDeJeu {
  // Classe qui représente une table de jeu de la roulette.
  // Cette classe contient des informations sur les joueurs présents à la table
  // et sur les mises en cours.

  static final int[] MANQUE = IntStream.rangeClosed(1, 18).toArray();
  static final int[] PASSE = IntStream.rangeClosed(19, 36).toArray();
  static final int[] ROUGE = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};
  static final int[] NOIR = {2, 4, 6, 8, 10, 11, 13, 15, 17, 20, 22, 24, 26, 28, 29, 31, 33, 35};
  static final int[] PAIRS = IntStream.rangeClosed(1, 36).filter(n -> n % 2 == 0).toArray();
  static final int[] IMPAIRS = IntStream.rangeClosed(1, 36).filter(n -> n % 2 == 1).toArray();

  // les numéros tels qu'ils sont disposés sur le tapis: trois lignes de douze
  // colonnes, la ligne du haut commençant par 3 et celle du bas par 1
  private static final int[][] NOMBRES = {
    {3, 6, 9, 12, 15, 18, 21, 24, 27, 30, 33, 36},
    {2, 5, 8, 11, 14, 17, 20, 23, 26, 29, 32, 35},
    {1, 4, 7, 10, 13, 16, 19, 22, 25, 28, 31, 34}
  };

  private final ArrayList<Joueur> joueurs = new ArrayList<>();
  private final ArrayList<Mise> mises = new ArrayList<>();

  static int[] colonne(int colonne) {
    // numéros d'une colonne du tapis (1: 1, 4, 7... ; 3: 3, 6, 9...)
    return IntStream.rangeClosed(1, 36).filter(n -> (n - 1) % 3 == colonne - 1).toArray();
  }

  static int[] douzaine(int douzaine) {
    // numéros d'une douzaine (1: 1 à 12 ; 2: 13 à 24 ; 3: 25 à 36)
    return IntStream.rangeClosed(12 * douzaine - 11, 12 * douzaine).toArray();
  }

  public ArrayList<Joueur> getJoueurs() {
    return this.joueurs;
  }

  public ArrayList<Mise> getMises() {
    return this.mises;
  }

  public void supprimerMises() {
    this.mises.clear();
  }

  public void ajouterJoueur(Joueur joueur) {
    // ajouter un joueur à la table de jeu
    joueurs.add(joueur);
  }

  public void ajouterJoueurs(int nombreJoueurs) {
    // méthode pour ajouter rapidement un nombre de joueurs avec un nom
    // correspondant à leur numéro
    for (int i = 0; i < nombreJoueurs; i++) {
      joueurs.add(new Joueur("Joueur n°" + (i + 1)));
    }
  }

  public boolean tousLesJoueursSontRuines() {
    return joueurs.stream().allMatch(joueur -> joueur.getJetons() == 0);
  }

  public void ajouterMise(Mise mise, int montant, String joueur) {
    mise.setMontant(montant);
    mise.setJoueur(joueur);
    mises.add(mise);
  }

  public void afficherPlateauDeJeu() {
    // afficher le plateau de jeu sur la console
    String separateur = "-".repeat(69);
    System.out.println(separateur);
    afficherNombres();
    afficherDouzaines();
    afficherChancesSimples();
    System.out.println(separateur);
  }

  private void afficherNombres() {
    // afficher les trois lignes de numéros, avec le zéro et le nom des colonnes
    for (int ligne = 0; ligne < NOMBRES.length; ligne++) {
      StringBuilder texte = new StringBuilder(String.format("%4s", ligne == 1 ? "0" : ""));
      for (int colonne = 0; colonne < NOMBRES[ligne].length; colonne++) {
        texte.append(String.format("%4s", NOMBRES[ligne][colonne]));
        if (colonne % 4 == 3) {
          texte.append(String.format("%4s", "|"));
        }
      }
      texte.append(String.format("%4s", (3 - ligne) + "eC"));
      System.out.println(texte);
    }
  }

  private void afficherDouzaines() {
    // afficher les douzaines
    StringBuilder texte = new StringBuilder();
    for (String douzaine : new String[] {"1 douzaine", "2 douzaines", "3 douzaines"}) {
      texte.append(String.format("%4s%16s", "", douzaine));
    }
    System.out.println(texte);
  }

  private void afficherChancesSimples() {
    // afficher les chances simples, deux par deux
    String[] chances = {"1 à 18", "pair", "noir", "rouge", "impair", "19 à 36"};
    StringBuilder texte = new StringBuilder();
    for (int i = 0; i < chances.length; i += 2) {
      texte.append(String.format("%4s%8s%8s", "", chances[i], chances[i + 1]));
    }
    System.out.println(texte);
  }

  public int getOffsetValue(int number, int xOffset, int yOffset) {
    // donne la valeur d'une case à partir de la valeur d'une autre case et d'un
    // décalage (offset) en lignes (x) et en colonnes (y) sur le tapis;
    // retourne -1 si la case n'existe pas
    int[] coordonnees = getCoordinate(number);
    if (coordonnees == null) {
      return -1;
    }
    int ligne = coordonnees[0] + xOffset;
    int colonne = coordonnees[1] + yOffset;
    if (ligne < 0 || ligne >= NOMBRES.length || colonne < 0 || colonne >= NOMBRES[0].length) {
      return -1;
    }
    return NOMBRES[ligne][colonne];
  }

  private static int[] getCoordinate(int value) {
    // retourne les coordonnées d'une case à partir de sa valeur
    for (int i = 0; i < NOMBRES.length; i++) {
      for (int j = 0; j < NOMBRES[i].length; j++) {
        if (NOMBRES[i][j] == value) {
          return new int[] {i, j};
        }
      }
    }
    return null;
  }
}
