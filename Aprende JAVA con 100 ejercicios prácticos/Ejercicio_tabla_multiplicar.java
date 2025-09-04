import java.util.Scanner;

public class Ejercicio_tabla_multiplicar {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.println("Escribe un número por pantalla");
        int num=scanner.nextInt();
        System.out.println("La tabla del "+num+" es");
        for (int i = 1; i <= 10; i++) {
        System.out.println(i*num);
        }

        scanner.close();
    }
}