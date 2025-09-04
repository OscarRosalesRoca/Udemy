public class Ejercicio_matrices_fila_igual {
    public static void main(String[] args) {
        int[][] matriz = {
            {1, 2, 3},
            {4, 4, 4},
            {8, 8, 8}
        };
        
        System.out.println(filaIdenticaMatriz(matriz, 2));
    }

    public static boolean filaIdenticaMatriz(int[][] matriz, int fila){
        
        fila -= 1;
        if(fila>=0 && fila<matriz.length){
            
            int primerValor = matriz[fila][0];
            
            for (int j = 1; j < matriz[0].length; j++) {
                if(primerValor != matriz[fila][j]){
                    return false;
                }
            }
            
            return true;
            
        }else{
            return false;
        }
    }
}
