import org.junit.*;
import static org.junit.Assert.*;

public class JaugeTest {

   @Test
   public void estBleueValeurEgalMin() {
	   Jauge jauge = new Jauge(0, 10, 0);
	   assertTrue("La jauge devrait etre bleue", jauge.estBleu());
	   
   }
	   
  }