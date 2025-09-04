public class Ejercicio_funciones_decimal_octal {

/*
    Crea una función que dándole un número deciaml nos lo pase a octal.
    Por ejemplo el 123 = 1 * 10^2 + 7 + 10^1 + 3 * 10^0
*/

    public static void main(String[] args) {
        System.out.println(decimalAOctal(123));
    }
    
    public static int decimalAOctal(int decimal){
        int octal = 0;
        int digito;
        int base = 1;
        
        final int DIVISOR = 8;
        
        while (decimal > 0) {
            digito = decimal % DIVISOR;
            octal += digito * base;
            base *= 10;
            decimal /= DIVISOR;
        }
        
        return octal;
    }
}
