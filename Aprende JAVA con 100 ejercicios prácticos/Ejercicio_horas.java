import java.util.Scanner;

public class Ejercicio_horas {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        final int SEG_HOR=3600;
        
        System.out.println("Escribe una cantidad de segundos");
        int seg=scanner.nextInt();
        
        int horas=seg/SEG_HOR;
        
        int segundos_restantes=seg%SEG_HOR;
        
        int min=segundos_restantes/60;
        
        seg=segundos_restantes%60;
        
        System.out.println("Son "+horas+" hora/s, "+min+" minuto/s y "+seg+" segundo/s");

        scanner.close();
    }
}
