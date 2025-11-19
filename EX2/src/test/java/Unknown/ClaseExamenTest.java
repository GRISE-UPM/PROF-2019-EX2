package Unknown;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.ArrayList;
import java.util.List;
import static Unknown.ClaseExamen.primos;
import static org.junit.jupiter.api.Assertions.*;

public class ClaseExamenTest {
    @Test
    public void Test6() throws EntradaInvalida {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(2);
        numeros.add(3);
        assertEquals(numeros,primos(6));
    }
    @Test
    public void Test13() throws EntradaInvalida {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(13);
        assertEquals(numeros,primos(13));
    }
    @Test
    public void Test15() throws EntradaInvalida {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(3);
        numeros.add(5);
        assertEquals(numeros,primos(15));
    }    @Test
    public void Test25() throws EntradaInvalida {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(5);
        numeros.add(5);
        assertEquals(numeros,primos(25));
    }
    @Test
    public void TestNegativo() throws EntradaInvalida {
        assertThrows(EntradaInvalida.class,() -> primos(0));
    }

}
