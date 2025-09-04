import java.util.Scanner;

public class Ejercicio_concatenar_palabras {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe palabras y cuando quieras parar escribe un blank space");
        
        String fraseTotal="";
        String frase=scanner.nextLine();
        
        while (!frase.equals(" ")){          
            fraseTotal+=frase+" ";
            System.out.println("Escrieb otra palabra");
            frase=scanner.nextLine();
        }
        
        System.out.println(fraseTotal);

        scanner.close();
    }
}
