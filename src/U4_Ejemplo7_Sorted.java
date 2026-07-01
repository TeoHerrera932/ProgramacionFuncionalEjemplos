import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class U4_Ejemplo7_Sorted {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Luis", "Pedro",
                "Alberto");
        List<String> ordenadosPorLongitud = nombres.stream()
                .sorted((a, b) -> Integer.compare(a.length(),
                        b.length()))
                .collect(Collectors.toList());
        System.out.println("Original: " + nombres);
        System.out.println("Ordenados por longitud: " +
                ordenadosPorLongitud);
    }
}