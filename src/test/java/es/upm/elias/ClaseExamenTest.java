package es.upm.elias;

import es.upm.elias.exceptions.EntradaInvalida;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ClaseExamenTest {

    @Test
    void testN6() {
        assertEquals(List.of(2, 3), ClaseExamen.primos(6));
    }

    @Test
    void testN13() {
        assertEquals(List.of(13), ClaseExamen.primos(13));
    }

    @Test
    void testN15() {
        assertEquals(List.of(3, 5), ClaseExamen.primos(15));
    }

    @Test
    void testN25() {
        assertEquals(List.of(5, 5), ClaseExamen.primos(25));
    }

    @Test
    void testEntradaInvalida() {
        assertThrows(EntradaInvalida.class, () -> ClaseExamen.primos(1));
    }
}
