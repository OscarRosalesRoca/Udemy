import java.util.Scanner;

public class Ejercicio_ecuacion_segundo_grado {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe el valor de a");
        int a = scanner.nextInt();
        System.out.println("Escribe el valor de b");
        int b = scanner.nextInt();
        System.out.println("Escribe el valor de c");
        int c = scanner.nextInt();
        
        double x1, x2;
        double discriminante = (Math.pow(b, 2) - 4 * a * c);
        
        if (discriminante > 0) {
            x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
            x2 = (-b - Math.sqrt(discriminante)) / (2 * a);

            System.out.println("Tiene dos soluciones reales:");
            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
        } else if (discriminante == 0) {
            x1 = -b / (2.0 * a); 
            
            System.out.println("Su única solución real es: " + x1);
        } else {
            System.out.println("No tiene soluciones reales (son complejas).");
        }

        scanner.close();
    }
}
