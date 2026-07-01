import java.util.Arrays;
import java.util.List;
public class U4_Ejemplo8_Reduce {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4);
        int sumaReduce = numeros.stream().reduce(0, Integer::sum);
        int sumaSum =
                numeros.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Suma con reduce: " + sumaReduce);
        System.out.println("Suma con sum(): " + sumaSum);
    }
}
