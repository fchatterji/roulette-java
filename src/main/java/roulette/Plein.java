package roulette;

class Plein extends Mise {
  // Représente une mise sur un seul numéro, zéro compris

  @Override
  public void setNumerosMises(String annonce) {
    numeros = new int[] {Integer.parseInt(annonce)};
  }

  @Override
  public void setMultiplicateur() {
    multiplicateurDeGain = 35;
  }

  @Override
  public void setExplication() {
    explication = "Entrez un seul numéro, entre 0 et 36.";
  }

  @Override
  public void validerAnnonce(String annonce) {
    if (!annonce.matches("^[0-9]+$")) {
      throw new IllegalArgumentException();
    }
  }

  @Override
  public void validerNumerosMises(TableDeJeu tableDeJeu) {
    if (numeros[0] < Bille.NUMERO_MIN || numeros[0] > Bille.NUMERO_MAX) {
      throw new IllegalArgumentException();
    }
  }
}
