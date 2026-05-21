package ejercicios;

public class EjercicioFlexiones {




    public static void main(String[] args) {
        // Variables: el profesor dicta el inicio y el final
        int inicio = 1;
        int fin = 20;
        
        System.out.println("Profesor: ¡Haremos flexiones desde " + inicio + " hasta " + fin + "!");
        System.out.println("Comienza el estudiante:\n");

        // El bucle recorre todos los números desde el inicio hasta el final
        for (int i = inicio; i <= fin; i++) {
            
            // Verificamos si el último dígito del número es 8
            if (i % 10 == 8) {
                System.out.println("¡Esparta!");
            } else {
                // Si no termina en 8, solo dice el número
                System.out.println(i);
            }
        }
    }

}