package tec;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

/**
 * Bonus : tests de PassagerStandard avec Mockito.
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
class PassagerStandardMockTest {

  // mock de Bus qui est aussi un Transport
  Bus creerBus() {
    return mock(Bus.class, withSettings().extraInterfaces(Transport.class));
  }

  @Test
  void testMonterDansAvecPlaceAssise() throws UsagerInvalideException {
    PassagerStandard p = new PassagerStandard("Kaylee", 5);
    Bus bus = creerBus();
    // le bus accepte la place assise
    doAnswer(appel -> {
      ((Passager) appel.getArgument(0)).accepterPlaceAssise();
      return null;
    }).when(bus).demanderPlaceAssise(p);

    p.monterDans((Transport) bus);

    verify(bus).demanderPlaceAssise(p);
    verify(bus, never()).demanderPlaceDebout(any());
    assertTrue(p.estAssis());
  }

  @Test
  void testMonterDansSansPlaceAssise() throws UsagerInvalideException {
    PassagerStandard p = new PassagerStandard("Jayne", 4);
    Bus bus = creerBus();
    // pas de place assise, seulement debout
    doAnswer(appel -> {
      ((Passager) appel.getArgument(0)).accepterPlaceDebout();
      return null;
    }).when(bus).demanderPlaceDebout(p);

    p.monterDans((Transport) bus);

    verify(bus).demanderPlaceAssise(p);
    verify(bus).demanderPlaceDebout(p);
    assertTrue(p.estDebout());
  }

  @Test
  void testMonterDansBusPlein() throws UsagerInvalideException {
    PassagerStandard p = new PassagerStandard("Inara", 5);
    Bus bus = creerBus();

    p.monterDans((Transport) bus);

    verify(bus).demanderPlaceAssise(p);
    verify(bus).demanderPlaceDebout(p);
    assertTrue(p.estDehors());
  }

  @Test
  void testNouvelArret() {
    PassagerStandard p = new PassagerStandard("Kaylee", 5);
    p.accepterPlaceAssise();
    Bus bus = creerBus();

    p.nouvelArret(bus, 4);
    verify(bus, never()).demanderSortie(any());

    p.nouvelArret(bus, 5);
    verify(bus).demanderSortie(p);
  }
}
