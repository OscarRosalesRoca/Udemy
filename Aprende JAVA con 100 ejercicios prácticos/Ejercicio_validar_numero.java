import java.util.Scanner;

public class Ejercicio_validar_numero {
    public static void main(String[] args) {
                Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe un número y comprobaremos si está entre el 0 y el 10");
        
        int num;
        
        do {  
            
            System.out.println("Escribe un número y comprobaremos si está entre el 0 y el 10");
            num=scanner.nextInt();
            
            if (!(num>=0 && num<=10)) {
                System.out.println("Debes escribir un número entre el 0 y el 10");
            }
            
        } while (!(num>=0 && num<=10));

        System.out.println("El número "+num+" está entre el 0 y el 10");

        scanner.close();
    }
}
