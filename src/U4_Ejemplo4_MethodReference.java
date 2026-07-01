import java.util.Arrays;
import java.util.List;
public class U4_Ejemplo4_MethodReference {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Pedro", "Juan");
        // Lambda
        nombres.forEach(n -> System.out.println(n));
        // Referencia a método
        nombres.forEach(System.out::println);
    }
}
