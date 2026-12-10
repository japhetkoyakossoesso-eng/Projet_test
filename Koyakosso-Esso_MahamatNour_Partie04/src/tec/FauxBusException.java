package tec;

// faussaire partie 4 : un bus qui refuse avec une exception non controlee
// pour verifier que monterDans() la transforme en UsagerInvalideException
class FauxBusException extends FauxBusVide {

  @Override
  public void demanderPlaceAssise(Passager p) {
    message = ":demanderPlaceAssise:";
    throw new IllegalStateException("le bus refuse le passager");
  }
}
