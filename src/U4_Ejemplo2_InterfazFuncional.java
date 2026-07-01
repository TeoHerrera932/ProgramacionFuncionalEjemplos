@FunctionalInterface
interface Operacion {
    int aplicar(int a, int b);
}
public class U4_Ejemplo2_InterfazFuncional {
    public static void main(String[] args) {
        // Lambda implementa Operacion.aplicar
        Operacion suma = (a, b) -> a + b;
        Operacion producto = (a, b) -> a * b;
        System.out.println("5 + 3 = " + suma.aplicar(5, 3));
        System.out.println("5 * 3 = " + producto.aplicar(5, 3));
    }
}
