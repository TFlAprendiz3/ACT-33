import java.util.Scanner;

public class Cafeteria {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        float CAFE = 1.50f;
        float SANDWICH = 2.50f;
        float JUGO = 2.00f;
        int clientes = 0;
        int producto = 0;
        int cantidad = 0;
        float precio = 0;
        float subtotal = 0;
        float total = 0;
        float totalDia = 0.0f;
        String nombre;
        char opcion;

        do {
            System.out.print("Ingrese el numero de clientes a atender: ");
            clientes = teclado.nextInt();
            if (clientes <= 0) {
                System.out.println("El numero de clientes debe ser MAYOR a 0");
            }
        } while (clientes <= 0);
        teclado.nextLine();

        for (int i = 1; i <= clientes; i++) {
            System.out.println("\nCliente: " + i);
            System.out.print("Ingrese el nombre del cliente: ");
            nombre = teclado.nextLine();
            total = 0;

            do {
                System.out.println("Menu de productos:");
                System.out.println("  1. Cafe          $1.50");
                System.out.println("  2. Sandwich      $2.50");
                System.out.println("  3. Jugo          $2.00");
                System.out.print("Elija una opcion del 1 al 3: ");
                producto = teclado.nextInt();

                while (producto < 1 || producto > 3) {
                    System.out.print("Elija una opcion del 1 al 3: ");
                    producto = teclado.nextInt();
                }

                do {
                    System.out.print("Cuantos productos desea comprar: ");
                    cantidad = teclado.nextInt();
                    if (cantidad <= 0) {
                        System.out.println("La cantidad debe ser MAYOR a 0.");
                    }
                } while (cantidad <= 0);
                teclado.nextLine();

                if (producto == 1) {
                    precio = CAFE;
                } else if (producto == 2) {
                    precio = SANDWICH;
                } else {
                    precio = JUGO;
                }

                subtotal = cantidad * precio;
                total = total + subtotal;
                System.out.printf("Subtotal: $%.2f%n", subtotal);

                System.out.print("Desea comprar otro producto? (s/n): ");
                opcion = teclado.next().charAt(0);
                teclado.nextLine();

            } while (opcion == 's' || opcion == 'S');

            totalDia = totalDia + total;

            System.out.printf("%s, su valor a pagar es: $%.2f%n", nombre, total);
        }

        System.out.printf("Total recaudado en el dia: $%.2f%n", totalDia);

    }
}