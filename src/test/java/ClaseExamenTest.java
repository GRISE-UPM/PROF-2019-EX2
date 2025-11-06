import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

public class ClaseExamenTest {
	
	@Test
	void primos_6Test(){
		List<Integer> result = ClaseExamen.primos(6);
 		assertEquals(Arrays.asList(2,3), result);
	}
	
	@Test
	void primos_13Test() {
		List<Integer> result = ClaseExamen.primos(13);
		assertEquals(Arrays.asList(13), result);
	}
	
	@Test
	void primos_15Test() {
		List<Integer> result = ClaseExamen.primos(15);
		assertEquals(Arrays.asList(3,5), result);
	}
	
	@Test
	void primos_25Test() {
		List<Integer> result = ClaseExamen.primos(25);
		assertEquals(Arrays.asList(5,5), result);
	}
	
	@Test
	void primos_EntradaInvalid_0() {
		assertThrows(IllegalArgumentException.class,() -> {
			ClaseExamen.primos(0);
		});
	}
	
	@Test
	void primos_EntradaInvalid_menos8() {
		assertThrows(IllegalArgumentException.class,() -> {
			ClaseExamen.primos(-8);
		});
	}
}
