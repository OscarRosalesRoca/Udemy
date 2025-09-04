import java.util.*;

public class Ejercicio_arrays_mini_ahorcado {
    public static void main(String[] args) {
        final int NUM_FALLOS_MAX = 6;

        String[] palabras = {
            "chiste",
            "elefante",
            "alberto",
            "coche",
            "llaves",
            "naranja"
        };

        Scanner sc = new Scanner(System.in);
        String palabraAdivinar = palabras[generaNumeroAleatorio(0, palabras.length - 1)];

        char[] caracteres = palabraAdivinar.toCharArray();
        boolean[] acertados = new boolean[caracteres.length];
        int numeroFallos = 0;

        Set<Character> letrasIntroducidas = new LinkedHashSet<>();
        char caracter;

        while (!palabraAcertada(acertados) && numeroFallos < NUM_FALLOS_MAX) {
            mostrarCaracteres(caracteres, acertados);
            System.out.print("Letras introducidas: ");
            mostrarLetrasIntroducidas(letrasIntroducidas);
            System.out.println("Escribe una letra:");

            String entrada = sc.next().toLowerCase();

            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Debes introducir una letra válida (a-z).");
                continue;
            }

            caracter = entrada.charAt(0);

            if (letrasIntroducidas.contains(caracter)) {
                System.out.println("Ya has introducido esa letra.");
                continue;
            }

            letrasIntroducidas.add(caracter);

            if (revelarCaracteres(caracter, caracteres, acertados) > 0) {
                System.out.println("Has acertado el caracter.");
            } else {
                numeroFallos++;
                if (numeroFallos < NUM_FALLOS_MAX) {
                    System.out.println("Has fallado, te quedan " + (NUM_FALLOS_MAX - numeroFallos) + " fallos.");
                }
            }
        }

        if (palabraAcertada(acertados)) {
            System.out.println("Has ganado");
        } else {
            System.out.println("Has perdido");
        }

        sc.close();
    }

    public static int generaNumeroAleatorio(int minimo, int maximo) {
        return (int) (Math.random() * (maximo - minimo + 1) + minimo);
    }

    public static void mostrarCaracteres(char[] caracteres, boolean[] acertados) {
        for (int i = 0; i < caracteres.length; i++) {
            if (acertados[i]) {
                System.out.print(caracteres[i] + " ");
            } else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }

    public static void mostrarLetrasIntroducidas(Set<Character> letras) {
        for (char c : letras) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    public static boolean palabraAcertada(boolean[] acertados) {
        for (boolean b : acertados) {
            if (!b) return false;
        }
        return true;
    }

    public static int revelarCaracteres(char caracter, char[] caracteres, boolean[] acertados) {
        int acertadas = 0;
        for (int i = 0; i < caracteres.length; i++) {
            if (caracteres[i] == caracter && !acertados[i]) {
                acertados[i] = true;
                acertadas++;
            }
        }
        return acertadas;
    }
}
