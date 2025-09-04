import java.util.Scanner;

public class Ejercicio_adivinar_numero {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);
        
        int maximo = 100;
        int minimo = 1;
        
        int  aleatorio = (int) (Math.random() * (maximo - minimo + 1) + (minimo));        
        int intentos=0;
        
        System.out.println("He escogido un número del 1 al 100 de manera aleatoria.");
        System.out.println("Prueba a adivinarlo:");
            
        while (intentos!=aleatorio) {            
            intentos=scanner.nextInt();
            if (intentos==aleatorio) {
                System.out.println("¡¡Enhorabuena!! Has acertado mi número secreto. ");
            } else {
                if (intentos<aleatorio) {
                    System.out.println("Buen intento, pero mi número es más grande");
                    System.out.println("¡Vuelve a probar!");
                } else {
                    System.out.println("Buen intento, pero mi número es más pequeño");
                    System.out.println("¡Vuelve a probar!");
                }
            }
        }

        scanner.close();
    }
}
