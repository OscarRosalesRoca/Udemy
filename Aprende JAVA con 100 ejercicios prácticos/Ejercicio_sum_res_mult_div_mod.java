import java.util.Scanner;

public class Ejercicio_sum_res_mult_div_mod {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Escribe dos números: ");
        
        int num1=scanner.nextInt();
        int num2=scanner.nextInt();
        
        int suma=num1+num2;
        int resta=num1-num2;
        int multiplicacion=num1*num2;
        
        System.out.println("La suma de "+num1+" y "+num2+" es: "+suma);
        System.out.println("La resta de "+num1+" y "+num2+" es: "+resta);
        System.out.println("La multiplicación de "+num1+" y "+num2+" es: "+multiplicacion);
        
        if (num2 == 0){
            System.out.println("No puedes dividir entre 0");
        } else {
            double division=(double)num1/num2;
            System.out.println("La división entre "+num1+" y "+num2+" es: "+division);
        }

        scanner.close();
    }
}
