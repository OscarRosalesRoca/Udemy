public class Ejercicio_funciones_pares_entre_dos_numeros {

/*
    Crea una función que una vez pasados 2 números muestre todos los pares entre esos 2 números
*/

    public static void main(String[] args) {
        paresEntre(1, 20);
    }

    public static void paresEntre(int inicio, int fin){

        if (inicio > fin) {
            int aux = inicio;
            inicio=fin;
            fin=aux;
        }
        
        
        for (int i = inicio; i < fin; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
        
    }
}
