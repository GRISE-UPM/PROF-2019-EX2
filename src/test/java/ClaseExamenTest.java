import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ClaseExamenTest {
	// Pruebas para varios casos invalidos
	@ParameterizedTest
	@ValueSource(ints = { 1, 0, -1, -4 })
	void testPrimosInvalidInput(int n) {
		assertThrows(IllegalArgumentException.class, () -> ClaseExamen.primos(n));
	}

	// Pruebas para los casos correctos
	@ParameterizedTest
	@MethodSource("primosCorrectInputStream")
	void testPrimosCorrectInput(int n, List<Integer> result) {
		assertEquals(result, ClaseExamen.primos(n));
	}

	static Stream<Arguments> primosCorrectInputStream() {
		return Stream.of(
			Arguments.of(2, List.of(2)),				// Caso 1
			Arguments.of(6, List.of(2, 3)),			// Caso 2
			Arguments.of(13, List.of(13)),				// Caso 3
			Arguments.of(15, List.of(3, 5)),			// Caso 4
			Arguments.of(25, List.of(5, 5)),			// Caso 5	
			Arguments.of(12, List.of(2, 2, 3)),	// Caso 6	
			Arguments.of(18, List.of(2, 3, 3))	// Caso 6
		);
	}
}
