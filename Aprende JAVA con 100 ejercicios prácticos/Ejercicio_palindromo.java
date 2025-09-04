import java.util.Scanner;

public class Ejercicio_palindromo {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe una frase");
        String frase=scanner.nextLine();
        
        String invertida="";
        
        char caracter;
        for (int i = frase.length()-1; i >= 0; i--) {
            caracter = frase.charAt(i);
            invertida += caracter;
        }
    
        if (invertida.equals(frase)) {
            System.out.println("La frase: "+frase+" es un palíndromo");
        } else {
            System.out.println("La frase: '"+frase+"' no es un palíndromo");
        }

        scanner.close();
    }
}
