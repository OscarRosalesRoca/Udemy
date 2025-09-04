import java.util.Scanner;

public class Ejercicio_bisiesto {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe un año en número, por ejemplo 2001");
        
        int anio=scanner.nextInt();
        
        if (anio%4==0 && anio%100!=0 || anio%400==0) {
            System.out.println("El año "+anio+" es un año bisiesto");
        } else {
            System.out.println("El año "+anio+" no es un año bisiesto");
        }

        scanner.close();
    }
}
