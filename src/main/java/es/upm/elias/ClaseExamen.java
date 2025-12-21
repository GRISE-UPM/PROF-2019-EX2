package es.upm.elias;

import es.upm.elias.exceptions.EntradaInvalida;

import java.util.ArrayList;
import java.util.List;

public class ClaseExamen {

    public static List<Integer> primos(int n) {
        List<Integer> resultado = new ArrayList<>();

        if (n <= 1) {
            throw new EntradaInvalida("n debe ser mayor que 1");
        }

        for (int i = 2; i * i <= n; i++) {
            while (n % i == 0) {
                resultado.add(i);
                n /= i;
            }
        }

        if (n > 1) {
            resultado.add(n);
        }

        return resultado;
    }

    public static void main(String[] args) {
        List<Integer> primos = primos(12);
        for (Integer n : primos) {
            System.out.println(n.intValue());
        }
    }
}
