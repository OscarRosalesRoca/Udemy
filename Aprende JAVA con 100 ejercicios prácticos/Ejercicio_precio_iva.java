import java.util.Scanner;

public class Ejercicio_precio_iva {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe un precio:");
        
        double precio=scanner.nextDouble();
        
        final double IVA=0.21;
        
        double valorIVA=IVA*precio;
        
        double precioIVA=precio+valorIVA;
        
        System.out.println("El precio de: "+precio+" con IVA del 21% es de: "+precioIVA);

        scanner.close();
    }
}
