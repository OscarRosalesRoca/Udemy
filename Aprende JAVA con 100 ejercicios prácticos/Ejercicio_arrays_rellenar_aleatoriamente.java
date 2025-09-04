public class Ejercicio_arrays_rellenar_aleatoriamente {
    public static void main(String[] args) {
        int[] numerosAleatorios = new int[10];

        int minimo = 5;
        int maximo = 10;

        rellenarArrayAleatorios(numerosAleatorios, minimo, maximo);
        
        mostrarArray(numerosAleatorios);
    }

    public static int generaNumeroAleatorio(int minimo, int maximo) {
        return (int) (Math.random() * (maximo - minimo + 1) + (minimo));
    }

    public static void rellenarArrayAleatorios(int[] array, int minimo, int maximo) {
        for (int i = 0; i < array.length; i++) {
            array[i] = generaNumeroAleatorio(minimo, maximo);
        }
    }
    
    public static void mostrarArray(int [] array){
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }    
}