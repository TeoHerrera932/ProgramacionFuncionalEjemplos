import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
public class U4_Ejemplo9_OperacionesComunes {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5, 1, 5, 9, 2, 9, 9);
        long distintos = nums.stream().distinct().count();
        Optional<Integer> maximo =
                nums.stream().max(Comparator.naturalOrder());
        System.out.println("Lista: " + nums);
        System.out.println("Cantidad de valores distintos: " +
                distintos);
        System.out.println("Máximo: " + maximo.orElse(null));
    }
}