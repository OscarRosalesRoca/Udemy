import java.util.Scanner;

public class Ejercicio_recorrer_cadena {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe una frase");
        String frase=scanner.nextLine();
        
        for (int i = 0; i < frase.length(); i++) {
            System.out.println(frase.charAt(i));
        }

        scanner.close();
    }
}
