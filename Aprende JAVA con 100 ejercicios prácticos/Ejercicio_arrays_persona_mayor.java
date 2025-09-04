public class Ejercicio_arrays_persona_mayor {
    public static void main(String[] args) {
        String[] nombres = {"Fernando", "Jaime", "Alberto", "Pepito"};
        int[] edades = {28, 31, 20, 10};

        int edadMayor = edades[0];
        int posicionMayor = 0;

        for (int i = 1; i < edades.length; i++) {
            if (edades[i] > edadMayor) {
                edadMayor = edades[i];
                posicionMayor = i;
            }
        }
        
        System.out.println("La persona más mayor es "+nombres[posicionMayor]+" con "+edadMayor+" años.");
    }
}