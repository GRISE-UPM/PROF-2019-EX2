import java.util.List;
import java.util.ArrayList;

public class ClaseExamen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(primos(12));
	}
	
	//m¨¦todos
	public static List<Integer> primos(int n){
		if(n<2) {
			throw new IllegalArgumentException("EntradaInvalida");
		}
		List<Integer> factors = new ArrayList();
		
		while(n%2 == 0) {
			factors.add(2);
			n /= 2;
		}
		
		for(int i = 3; i * i <= n; i += 2) {
			while(n%i == 0) {
				factors.add(i);
				n /= i;
			}
		}
		
		if(n>1) {
			factors.add(n);
			}
		return factors;
		}
	}
