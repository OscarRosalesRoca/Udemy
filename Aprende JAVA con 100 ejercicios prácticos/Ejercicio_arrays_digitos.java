import java.util.Scanner;

/*
    Crea una función que dado un número natural me devuelca sus dígitos
    en un array.
*/

public class Ejercicio_arrays_digitos {
    public static void main(String[] args) {
        int numero = validarNumero(0, Integer.MAX_VALUE);

        int[] numeros = digitosNumeroArray(numero);

        mostrarArray(numeros);
    }

    public static int validarNumero(int minimo, int maximo) {

        Scanner sc = new Scanner(System.in);

        if (minimo > maximo) {
            int aux = minimo;
            minimo = maximo;
            maximo = aux;
        }

        int num;

        do {

            System.out.println("Escribe un número...");
            num = sc.nextInt();

            if (!(num >= minimo && num <= maximo)) {
                System.out.println("Debes escribir un número entre el " + minimo + " y el " + maximo);
            }

        } while (!(num >= minimo && num <= maximo));
        sc.close();

        return num;
    }

    public static int[] digitosNumeroArray(int numero) {

        final int DIVISOR = 10;

        int numCifras = 0;

        for (int i = numero; i > 0; i /= DIVISOR) {
            numCifras++;
        }

        int[] digitos = new int[numCifras];

        //Mostrar el array de derecha a izquierda:
        for (int i = numero, j = 0; i > 0; i /= DIVISOR, j++) {
            digitos[j] = i % DIVISOR;
        }
        
        //Mostrar el array de izquierda a derecha
        for (int i = numero, j = numCifras - 1; i > 0; i /= DIVISOR, j--) {
            digitos[j] = i % DIVISOR;
        }

        return digitos;
    }

    public static void mostrarArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}
