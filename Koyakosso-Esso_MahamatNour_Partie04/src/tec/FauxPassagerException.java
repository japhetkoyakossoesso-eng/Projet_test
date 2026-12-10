package tec;

// faussaire partie 4 : un passager qui plante a chaque arret
// pour verifier que allerArretSuivant() transforme l'erreur
class FauxPassagerException extends FauxPassager {

  @Override
  public void nouvelArret(Bus bus, int numeroArret) {
    throw new IllegalStateException("erreur au nouvel arret " + numeroArret);
  }
}
