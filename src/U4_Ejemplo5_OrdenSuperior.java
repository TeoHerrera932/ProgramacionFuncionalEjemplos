import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
public class U4_Ejemplo5_OrdenSuperior {
    static List<String> filtrar(List<String> datos, Predicate<String>
            criterio) {
        List<String> salida = new ArrayList<>();
        for (String s : datos) {
            if (criterio.test(s)) salida.add(s);
        }
        return salida;
    }
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Luis", "Pedro",
                "Alberto");
        List<String> empiezanConA = filtrar(nombres, n ->
                n.startsWith("A"));
        List<String> largos = filtrar(nombres, n -> n.length() >= 5);
        System.out.println("Empiezan con A: " + empiezanConA);
        System.out.println("Largos (>=5): " + largos);
    }
}
