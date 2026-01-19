package es.upm.liedodo;

import java.util.ArrayList;
import java.util.List;


public class ClaseExamen 
{
    /* Calcule la descomposición en números primos de un entero n positivo mayor que 1. 
    *  Por ejemplo, para n = 12, la función deberá devolver [2, 2, 3]. 
    *  No hace falta devolver el número 1.*/
    public static List<Integer> primos(int n) throws EntradaInvalida{
        //DL - Devolver error si n <= 1
        if (n <= 1){
            throw new EntradaInvalida("El numero debe ser mayor que 1");
        }

        List<Integer> factores = new ArrayList<>();

        //DL - Dividir primero entre 2
        while (n % 2 == 0){
            factores.add(2);
            n = n / 2;
        }

        //DL - Dividir entre números impares
        for (int i = 3; i <= Math.sqrt(n); i += 2){
            while (n % i == 0){
                factores.add(i);
                n = n / i;
            }
        }

        //DL - Si n sigue siendo mayor que 2, significa que es un primo.
        if (n > 2){
            factores.add(n);
        }

        return factores;
    }
}
