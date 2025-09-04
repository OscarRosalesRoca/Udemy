import java.util.Scanner;

public class Ejercicio_invertir_cadena {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe una frase: ");
        String frase=scanner.nextLine();
        
        String invertida="";
        
        char caracter;
        for (int i = frase.length() -1; i >= 0; i--) {
            caracter = frase.charAt(i);
            invertida += caracter;
        }
    
        System.out.println(invertida);

        scanner.close();
    }
}
