import java.util.Scanner;

public class Ejercicio_numero_perfecto {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        int num;
        
        do {
            
            System.out.println("Escribe un número");
            num=scanner.nextInt();
            
            if (!(num >=0)) {
                System.out.println("Debes escribir un número mayor que 0");
            }
            
        } while (!(num >= 0));             
            
        int suma = 0;
        
        for (int i = 1; i < num; i++) {
            
            if (num % i == 0) {
                suma += i;
            }
        }
        
        if (num == suma) {
            System.out.println(num+" es un número perfecto");
        } else {
            System.out.println(num+" no es un número perfecto");
        }

        scanner.close();
    }
}
