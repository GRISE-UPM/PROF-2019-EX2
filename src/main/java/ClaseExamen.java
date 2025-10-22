import java.util.ArrayList;
import java.util.List;

public class ClaseExamen {
	public static List<Integer> primos(int n) {
		if(n <= 1) throw new IllegalArgumentException("n debe ser un entero positivo mayor que 1, pero es " + n);

		List<Integer> factores = new ArrayList<>();

		// Dividimos por 2 mientras sea posible
        while (n % 2 == 0) {
            factores.add(2);
            n /= 2;
        }

        // Probamos con los números impares
        for (int i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                factores.add(i);
                n /= i;
            }
        }

        // Si al final n > 2, significa que es un primo
        if (n > 2) {
            factores.add(n);
        }

        return factores;
	}
}
