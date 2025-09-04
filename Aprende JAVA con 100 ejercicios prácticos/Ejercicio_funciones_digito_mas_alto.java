public class Ejercicio_funciones_digito_mas_alto {

/*
    Crea una función que dado un número, decir cual es el digito mas alto que tiene
*/

    public static void main(String[] args) {
        System.out.println(digitoMasAlto(5218));
    }

    public static int digitoMasAlto(int numero) {

        final int DIVISOR = 10;

        int mayor = 0;

        for (int i = numero; i > 0; i /= DIVISOR) {

            if ((i % DIVISOR) > mayor) {
                mayor = i % DIVISOR;
            }
        }

        return mayor;

    }    
}
