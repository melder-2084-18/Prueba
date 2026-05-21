package ejercicios;

import java.util.Scanner;

public class EjercicioInversion {

    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        
       
        double fortuna = 1.0;
        int diasGanadosConsecutivos = 0;
        
        System.out.println("=== SIMULADOR DE INVERSIONES ===");
        System.out.println("Fortuna inicial: $" + fortuna + "\n");

    
        for (int dia = 1; dia <= 30; dia++) {
            System.out.println("--- Día " + dia + " ---");
            
           
            if (diasGanadosConsecutivos == 3) {
                double comision = fortuna / 3.0;
                fortuna = fortuna - comision;
                System.out.println("¡Comisión del sistema! Te han descontado 1/3 de tu fortuna ($" + String.format("%.2f", comision) + ").");
                diasGanadosConsecutivos = 0; 
            }
            
           
            System.out.print("Ingresa cuánto dinero ganas o pierdes hoy: ");
            double dineroHoy = scanner.nextDouble();
            
           
            fortuna = fortuna + dineroHoy;
            
           
            if (dineroHoy > 0) {
                diasGanadosConsecutivos++;
                System.out.println("¡Día positivo! Racha de ganancias: " + diasGanadosConsecutivos + " día(s).");
            } else {
                diasGanadosConsecutivos = 0;
                System.out.println("Sin ganancias. La racha vuelve a 0.");
            }
            
            System.out.println("Fortuna actual: $" + String.format("%.2f", fortuna) + "\n");
        }
     
        System.out.println("=== FIN DEL MERCADO ===");
        System.out.println("Después de 30 días, te quedas con un total de: $" + String.format("%.2f", fortuna));
        
        scanner.close(); 
    }

}