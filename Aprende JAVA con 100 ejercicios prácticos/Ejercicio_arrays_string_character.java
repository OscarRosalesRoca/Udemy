import java.util.Scanner;

public class Ejercicio_arrays_string_character {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        
        
        System.out.println("Escribe una frase:");
        String frase=sc.nextLine();
        
        //1r forma
        char[] caracteres = new char[frase.length()];
        
        char caracter;
        for (int i = 0; i < caracteres.length; i++) {
            caracter=frase.charAt(i);
            caracteres[i]=caracter;
        }
        
        mostrarArray(caracteres);
        
        
        //2n forma
        caracteres = frase.toCharArray();
        
        mostrarArray(caracteres);

        sc.close();
    }

    public static void mostrarArray(char[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    } 
}
