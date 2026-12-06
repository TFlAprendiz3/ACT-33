import java.util.Scanner;

public class Fact {
    public static void main(String[] args) {
        // Creamos un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número entero positivo: ");
        int numero = scanner.nextInt();

        // Validamos que el número no sea negativo
        if (numero < 0) {
            System.out.println("El factorial no está definido para números negativos.");
        } else {
            // Usamos 'long' en lugar de 'double' o 'int' para evitar decimales 
            // y permitir calcular factoriales un poco más grandes (hasta 20!)
            long factorial = 1;

            for (int i = 1; i <= numero; i++) {
                factorial *= i; // Multiplicación acumulativa
            }

            System.out.println("El factorial de " + numero + " es: " + factorial);
        }

        // Cerramos el scanner para liberar recursos
        scanner.close();
    }
}