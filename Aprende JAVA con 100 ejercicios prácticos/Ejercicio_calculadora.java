import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio_calculadora {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        boolean salir = false;
        
        int num1, num2, resultado = 0, opcion;
        
        String respuesta;
        
        while (!salir) {
        
            System.out.println("Escribe un número");
            num1 = scanner.nextInt();
            System.out.println("\nEscribe otro número");
            num2 = scanner.nextInt();
            
            System.out.println("\nOpciones disponibles entre: "+num1+" y "+num2);
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Módulo");
            System.out.println("6. Salir");
            
            try {
            
            System.out.println("\nEscoge y escribe una de las opciones");
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    resultado = num1+num2;
                    break;
                case 2:
                    resultado = num1-num2;
                    break;
                case 3:
                    resultado = num1*num2;
                    break;
                case 4:
                    if (num2==0) {
                        System.out.println("No puedes dividir entre 0");
                    } else {
                        
                        double div = (double)num1/num2;
                        System.out.println("El resultado es "+div);
                        
                    }
                    break;
                case 5:
                    resultado= num1%num2;
                    break;
                default:
                    System.out.println("Solo números entre el 1 y el 5");
            }
            
            if (opcion != 4) {
                System.out.println("El resultado es "+resultado);
            }
            
        } catch (InputMismatchException e) {
            System.out.println("Debes insertar un número");
            scanner.next();
        }
            
            System.out.println("¿Quieres continuar? (S/N)");
            respuesta = scanner.next().toLowerCase().trim();
            
            if (respuesta.charAt(0)=='n') {
                salir = true;
            }
            
        }
        
        scanner.close();
    }
}
