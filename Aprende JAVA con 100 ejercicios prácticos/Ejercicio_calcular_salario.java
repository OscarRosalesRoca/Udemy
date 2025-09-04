import java.util.Scanner;

enum PuestoDeTrabajo {
    VENDEDOR,
    DIRECTOR,
    CONSERJE;
}

public class Ejercicio_calcular_salario {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Escribe un salario");
        double salarioBase = scanner.nextDouble();
        
        System.out.println("Escribe un puesto de trabajo: (vendedor/director/conserje)");
        String puesto = scanner.next().toUpperCase().trim();
        
        boolean existe = false;
        
        for (PuestoDeTrabajo p:PuestoDeTrabajo.values()){
            if (puesto.equals(p.name())) {
                existe = true;
            }
        }
        
        if (existe) {
            
            double salarioFinal = salarioBase;
            PuestoDeTrabajo p = PuestoDeTrabajo.valueOf(puesto);
            
            switch (p) {
                case VENDEDOR:
                    salarioFinal+=500;
                    break;
                case DIRECTOR:
                    salarioFinal+=1000;
                    break;
                case CONSERJE:
                    salarioFinal+=100;
                    break;
            }
            
            System.out.println("El salario final es "+salarioFinal);
                    
        } else {
            System.out.println("Ese puesto de trabajo no lo puedo contabilizar");
        }

        scanner.close();
    }
}
