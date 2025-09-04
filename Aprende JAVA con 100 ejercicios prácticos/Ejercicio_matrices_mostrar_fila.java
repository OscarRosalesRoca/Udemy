public class Ejercicio_matrices_mostrar_fila {
    public static void main(String[] args) {
        int [][] matriz = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        
            muestraFilaMatriz(matriz, 2);
        
    }
        
    public static void muestraFilaMatriz(int[][] matriz, int fila){

        fila -= 1;
        if (fila >=0 && fila < matriz.length) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.println(matriz[fila][j]);
            }
        } else {
            System.out.println("La fila no es correcta");
        }
    }
}