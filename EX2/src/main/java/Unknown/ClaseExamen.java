package Unknown;
import java.util.ArrayList;
import java.util.List;

public class ClaseExamen
{
    public static List<Integer> primos (int n) throws EntradaInvalida {
        List<Integer> num = new ArrayList<>();
        if(n>=2){
            for (int i = 2; i <= n; i++){
                if(n%i==0){
                    num.add(i);
                    n=n/i;
                    i-=1;//volver a comprobar este número una vez que es valido
                }
            }
        }else{
            throw new EntradaInvalida();
        }
        return num;
    }
}
