import java.util.Arrays;

public class Ejercicio_arrays_mayor_menor {
    public static void main(String[] args) {
        int[] array1 = {4,70,8,90,88,5};
        System.out.println("V1");
        mayorMenorArray(array1);
        int[] array2 = {4,680,3,90,5};
        System.out.println("\nV2");
        mayorMenorArrayV2(array2);
    }

    public static void mayorMenorArray(int [] array) {
        
        int mayor = array[0];
        int menor = array[0];
        
        for (int i = 1; i < array.length; i++) {
            
            if (array[i] > mayor) {
                mayor = array [i];
            }
            
            if (array[i] < menor) {
                menor = array[i];
            }
        }
        
        System.out.println("Mayor: "+mayor);
        System.out.println("Menor: "+menor);
    }
    
    public static void mayorMenorArrayV2(int[] array) {
        Arrays.sort(array);
        
        int mayor = array[array.length-1];
        int menor = array [0];
        
        System.out.println("Mayor: "+mayor);
        System.out.println("Menor: "+menor);
    }
}
