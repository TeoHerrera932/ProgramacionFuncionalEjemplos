import java.util.Comparator;
public class U4_Ejemplo1_LambdaVsAnonima {
    public static void main(String[] args) {
        // Antes: clase anónima (más verboso)
        Comparator<String> c1 = new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return a.compareTo(b);
            }
        };
        // Después: lambda (misma idea, más concisa)
        Comparator<String> c2 = (a, b) -> a.compareTo(b);
        System.out.println("c1.compare(Ana, Luis) = " +
                c1.compare("Ana", "Luis"));
        System.out.println("c2.compare(Ana, Luis) = " +
                c2.compare("Ana", "Luis"));
    }
}
