package roulette;

class Douzaine extends Mise {
  // Représente une mise sur une douzaine: 1 à 12, 13 à 24 ou 25 à 36

  @Override
  public void setNumerosMises(String annonce) {
    int choix = Integer.parseInt(annonce);
    numeros = choix >= 1 && choix <= 3 ? TableDeJeu.douzaine(choix) : new int[] {};
  }

  @Override
  public void setMultiplicateur() {
    multiplicateurDeGain = 2;
  }

  @Override
  public void setExplication() {
    explication =
        "1: Première douzaine\n"
            + "2: Deuxième douzaine\n"
            + "3: Troisième douzaine\n"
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
