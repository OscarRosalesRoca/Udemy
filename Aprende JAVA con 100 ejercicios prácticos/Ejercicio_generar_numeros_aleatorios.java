import java.util.Scanner;

public class Ejercicio_generar_numeros_aleatorios {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        int maximo = 10;
        int minimo = 1;
        
        // 0 * (10 - 1 + 1) + (1) = 1
        // 1 * (10 - 1 + 1) + (1) =11
        
        int  aleatorio;
        for (int i = 0; i < 10; i++) {
            aleatorio = (int) (Math.random() * (maximo - minimo + 1) + (minimo));
            System.out.println(aleatorio);
        }

        scanner.close();
    }
}