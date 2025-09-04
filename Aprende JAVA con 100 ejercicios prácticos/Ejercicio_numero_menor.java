import java.util.Scanner;

public class Ejercicio_numero_menor {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe dos números: ");
        int num1=scanner.nextInt();
        int num2=scanner.nextInt();
        
        if (num1>num2) {
            System.out.println("El "+num1+" es más grande que el "+num2);
        } 
        if (num2>num1) {
            System.out.println("El "+num2+" es más grande que el "+num1);
        } 
        if (num1==num2) {
            System.out.println("Ambos números son iguales");
        }

        scanner.close();
    }
}
