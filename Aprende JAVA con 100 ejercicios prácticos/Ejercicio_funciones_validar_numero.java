import java.util.Scanner;

public class Ejercicio_funciones_validar_numero {

/*
    Crea una función que valide un número entre dos números.
    Necesitamos dos parámetros númericos
*/

    public static void main(String[] args) {
        validarNumero(1, 4);
    }

    public static int validarNumero(int minimo, int maximo){
        Scanner sc = new Scanner(System.in);
        
        if (minimo > maximo) {
            int aux=minimo;
            minimo=maximo;
            maximo=aux;
        }
        
        int num;
        
        do {  
            
            System.out.println("Escribe un número...");
            num=sc.nextInt();
            
            if (!(num>=minimo && num<=maximo)) {
                System.out.println("Debes escribir un número entre el "+minimo+" y el "+maximo);
            }
            
        } while (!(num>=minimo && num<=maximo));
        sc.close();

        return num;
    }
}