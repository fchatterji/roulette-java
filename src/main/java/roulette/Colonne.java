package roulette;

class Colonne extends Mise {
  // Représente une mise sur l'une des trois colonnes du tapis

  @Override
  public void setNumerosMises(String annonce) {
    int choix = Integer.parseInt(annonce);
    numeros = choix >= 1 && choix <= 3 ? TableDeJeu.colonne(choix) : new int[] {};
  }

  @Override
  public void setMultiplicateur() {
    multiplicateurDeGain = 2;
  }

  @Override
  public void setExplication() {
    explication =
        "1: Première colonne\n"
            + "2: Deuxième colonne\n"
            + "3: Troisième colonne\n"
            + "(entrez un chiffre entre 1 et 3)";
  }

  @Override
  public void validerAnnonce(String annonce) {
    if (!annonce.matches("^[0-9]$")) {
      throw new IllegalArgumentException();
    }
  }

  @Override
  public void validerNumerosMises(TableDeJeu tableDeJeu) {
    if (numeros.length == 0) {
      throw new IllegalArgumentException();
    }
  }
}
