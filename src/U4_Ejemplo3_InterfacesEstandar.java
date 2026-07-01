import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
public class U4_Ejemplo3_InterfacesEstandar {
    public static void main(String[] args) {
        List<Integer> notas = Arrays.asList(10, 7, 4, 9, 3, 8);
        Predicate<Integer> aprobado = n -> n >= 7; //
        //condición
        Function<Integer, String> etiqueta = n -> "Nota=" + n; //
        //transformación
        Consumer<String> imprimir = s -> System.out.println(s); //
        //efecto
        Supplier<String> separador = () -> "----"; //
        //proveedor
        System.out.println(separador.get());
        for (Integer n : notas) {
            if (aprobado.test(n)) {
                imprimir.accept(etiqueta.apply(n));
            }
        }
        System.out.println(separador.get());
    }
}