public class Ejercicio_pares {
    public static void main(String[] args) {
        for (int i = 0; i <= 10; i++) {
            if(i%2==0){
                System.out.println("El número "+i+" es par");
            }
        }
        System.out.println(" ");
        
        int aux=0;
        while (aux<=10) {            
            if (aux%2==0) {
                System.out.println("El número "+aux+" es par");
            }
            aux++;
        }
    }
}
