public class Ejercicio_arrays_numero_mas_repetido {
    public static void main(String[] args) {
        int[] a = {1, 5, 4, 3, 1, 2, 4, 3, 4, 6, 5, 5, 3, 3};

        int contador = 0;
        int mayor = 0;
        int mayorRepeticiones = 0;

        int numeroBuscado; //Primer bucle
        int numeroActual; // Segundo bucle o bucle anidado
        for (int i = 0; i < a.length; i++) {
            numeroBuscado = a[i];
            contador = 0;
            for (int j = 0; j < a.length; j++) {
                numeroActual = a[j];
                if (numeroBuscado == numeroActual) {
                    contador++;
                }
            }

            if (contador >= mayorRepeticiones) {
                mayor = numeroBuscado;
                mayorRepeticiones = contador;
            }
        }

        System.out.println("El número mas repetido es "+mayor+" con "+contador+" repeticiones.");
    }
}