import java.util.Scanner;

public class Ejercicio_arrays_crear_mostrar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        int[] numeros = new int [3];
    
        System.out.println("Insertando números");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Inserta un numero en la posicion "+i);
            numeros[i] = sc.nextInt();
        }
        
        System.out.println("\nMostrando array:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

        sc.close();
    }
}
