import java.util.Scanner;

public class Ejercicio_matrices_basico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int[][] matriz =  new int[3][3];

        //rellenar
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length ; j++) {
                System.out.println("Escribe un número en la posicion i: "+i+" j: "+j);
                matriz[i][j] = sc.nextInt();
            }
        }
        
        System.out.println(" ");
        
        //mostrar
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length ; j++) {
                System.out.print(matriz[i][j]+" ");
            }
            System.out.println(" ");
        }

        sc.close();
    }
}