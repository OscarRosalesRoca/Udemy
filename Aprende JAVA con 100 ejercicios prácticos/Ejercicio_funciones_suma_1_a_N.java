public class Ejercicio_funciones_suma_1_a_N {
    public static void main(String[] args) {
        int n1 = 5;
        
        //1º forma de llamada
        int res = suma1N(n1);
        
        System.out.println(res);

        //2º forma de llamada
        System.out.println(suma1N(n1));

    }
    
    public static int suma1N(int n){
    
        int suma = 0;

        for (int i = 0; i < n; i++) {
            suma += i;
        }
        return suma;
    }
}