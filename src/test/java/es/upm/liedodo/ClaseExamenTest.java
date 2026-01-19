package es.upm.liedodo;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class ClaseExamenTest 
{
    //DL - Caso de prueba n = 6
    @Test
    void  primos6Test() throws EntradaInvalida {
        List<Integer> listPrimoEsperado = Arrays.asList(2, 3);
        List<Integer> listPrimos = ClaseExamen.primos(6);
        assertEquals(listPrimoEsperado, listPrimos);
    }

    //DL - Caso de prueba n = 13
    @Test
    void  primos13Test() throws EntradaInvalida {
        List<Integer> listPrimoEsperado = Arrays.asList(13);
        List<Integer> listPrimos = ClaseExamen.primos(13);
        assertEquals(listPrimoEsperado, listPrimos);
    }

    //DL - Caso de prueba n = 15
    @Test
    void  primos15Test() throws EntradaInvalida {
        List<Integer> listPrimoEsperado = Arrays.asList(3, 5);
        List<Integer> listPrimos = ClaseExamen.primos(15);
        assertEquals(listPrimoEsperado, listPrimos);
    }

    //DL - Caso de prueba n = 25
    @Test
    void  primos25Test() throws EntradaInvalida {
        List<Integer> listPrimoEsperado = Arrays.asList(5, 5);
        List<Integer> listPrimos = ClaseExamen.primos(25);
        assertEquals(listPrimoEsperado, listPrimos);
    }

    //DL - Caso de prueba entrada inválida
    @Test
    void  primosEntradaInvalidaTest() throws EntradaInvalida {
        assertThrows(EntradaInvalida.class, () -> ClaseExamen.primos(1));
    }
}
