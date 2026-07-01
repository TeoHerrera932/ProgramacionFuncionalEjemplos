import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class U4_Ejemplo10_RefactorLegible {
    static boolean esAprobadoYNombreLargo(Estudiante e) {
        return e.nota >= 7 && e.nombre.length() >= 4;
    }
    static class Estudiante {
        String nombre;
        int nota;
        Estudiante(String nombre, int nota) { this.nombre = nombre;
            this.nota = nota; }
        @Override public String toString() { return nombre + "(" + nota
                + ")"; }
    }
    public static void main(String[] args) {
        List<Estudiante> est = Arrays.asList(
                new Estudiante("Ana", 10),
                new Estudiante("Luis", 6),
                new Estudiante("Pedro", 8),
                new Estudiante("Juan", 7)
        );
        List<Estudiante> resultado = est.stream()

                .filter(U4_Ejemplo10_RefactorLegible::esAprobadoYNombreLargo) //
        //referencia a método
                .collect(Collectors.toList());
        System.out.println("Resultado: " + resultado);
    }
}