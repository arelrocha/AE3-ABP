import java.util.Scanner;

public class AdivinaNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Generar número aleatorio entero entre 1 y 100
        int numeroSecreto = (int)(Math.random() * 101);;

        int intento;

        System.out.println("Adivina el número (entre 1 y 100):");

        while (true) {
            System.out.print("Ingresa tu número: ");
            intento = scanner.nextInt(); 

            if (intento < numeroSecreto) {
                System.out.println("Intenta con un número más grande.");
            } else if (intento > numeroSecreto) {
                System.out.println("Intenta con un número más pequeño.");
            } else {
                System.out.println("¡Has adivinado el número!");
                break; 
            }
        }

        scanner.close();
    }
    
}
