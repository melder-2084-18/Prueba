package ejercicios;

public class EjercicioVampiro {


    public static void main(String[] args) {
        // Variables iniciales
        double nivelProtector = 85.0;
        int horas = 0;
        
        System.out.println("El vampiro sale de su castillo. Nivel inicial: " + nivelProtector);

        // El bucle sigue mientras el vampiro no tenga que huir al castillo
        while (nivelProtector >= 10) {
            horas++; // Pasa una hora
            
            // El sol reduce un 15% del nivel ACTUAL
            nivelProtector = nivelProtector - (nivelProtector * 0.15);
            
            // Si la hora es múltiplo de 5, transpira y pierde 6 niveles extra
            if (horas % 5 == 0) {
                nivelProtector = nivelProtector - 6;
            }
            
            System.out.println("Hora " + horas + " - Nivel de protector: " + String.format("%.2f", nivelProtector));
            
            // Verificamos si en esta hora el protector bajó de 10
            if (nivelProtector < 10) {
                System.out.println("\n¡Alerta! En la hora " + horas + " el protector bajó de 10.");
                break; // Rompemos el bucle porque el vampiro tiene que regresar
            }
        }
        
        // El total de horas soportadas son las horas previas a que bajara de 10
        int horasSoportadas = horas - 1;
        System.out.println("El vampiro soporta " + horasSoportadas + " horas completas al aire libre.");
    }

}