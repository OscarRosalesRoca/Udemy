import java.util.Scanner;

public class Ejercicio_arrays_letra_DNI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        char letrasNIF[] = {'T','R','W','A','G','M','Y','F','P','D','X',
            'B','N','J','Z','S','Q','V','H','L','C','K','E'};

        System.out.println("Escribe tu número de DNI:");
        int dni = sc.nextInt();
        
        final int DIVISOR = 23;
        
        int indiceLetra = dni % DIVISOR;
        
        System.out.println(dni+""+letrasNIF[indiceLetra]);

        sc.close();
    }
}
