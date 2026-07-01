import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class U4_Ejemplo6_StreamBasico {
    public static void main(String[] args) {
        List<String> palabras = Arrays.asList("uno", "dos", "tres",
                "programacion", "java");
        List<String> resultado = palabras.stream()
                .filter(p -> p.length() > 3)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Original: " + palabras);
        System.out.println("Resultado: " + resultado);
    }
}
