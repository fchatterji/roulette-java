package roulette;

class PasseManque extends Mise {
  // Représente une mise sur manque (1 à 18) ou passe (19 à 36)

  @Override
  public void setNumerosMises(String annonce) {
    int choix = Integer.parseInt(annonce);
    switch (choix) {
      case 1:
        numeros = TableDeJeu.MANQUE;
        break;
      case 2:
        numeros = TableDeJeu.PASSE;
        break;
      default:
        numeros = new int[] {};
        break;
    }
  }

  @Override
  public void setMultiplicateur() {
    multiplicateurDeGain = 1;
  }

  @Override
  public void setExplication() {
    explication =
        "1: Manque (numéros entre 1 et 18)\n"
            + "2: Passe (numéros entre 19 et 36)\n"
            + "(entrez un chiffre entre 1 et 2)";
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
