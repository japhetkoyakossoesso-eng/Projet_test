package tec;

// faussaire partie 4 : un bus qui refuse avec une exception non controlee
// pour verifier que monterDans() la transforme en UsagerInvalideException
// partie 5 : refuse aussi la place debout (le lunatique ne demande que debout)
class FauxBusException extends FauxBusVide {

  @Override
  public void demanderPlaceAssise(Passager p) {
    message = ":demanderPlaceAssise:";
    throw new IllegalStateException("le bus refuse le passager");
  }

  @Override
  public void demanderPlaceDebout(Passager p) {
    message = ":demanderPlaceDebout:";
    throw new IllegalStateException("le bus refuse le passager");
  }
}
