package roulette;

class ChanceSimple extends Mise {
  // Représente une mise sur une chance simple: manque, passe, rouge, noir,
  // pair ou impair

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
      case 3:
        numeros = TableDeJeu.ROUGE;
        break;
      case 4:
        numeros = TableDeJeu.NOIR;
        break;
      case 5:
        numeros = TableDeJeu.PAIRS;
        break;
      case 6:
        numeros = TableDeJeu.IMPAIRS;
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
            + "3: Numéros rouges\n"
            + "4: Numéros noirs\n"
            + "5: Numéros pairs\n"
            + "6: Numéros impairs\n"
            + "(entrez un chiffre entre 1 et 6)";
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
