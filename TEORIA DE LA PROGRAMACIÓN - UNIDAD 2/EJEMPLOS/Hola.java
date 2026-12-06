import java.util.Scanner;

public class Hola {
    public static void main (String [] args){
        float a, b, c = 0.0f;
        int option = 0;

        //Leer
        //scanf
        System.out.println ("Bienvenido a la calculadora \n Menu");
        System.out.println ("Opcion 1: Suma");
        System.out.println ("Opcion 2: Resta");
        System.out.println ("Opcion 3: Multiplicacion");
        System.out.println ("Opcion 4: Division");
        option = sc.nextInt();

        //DATOS

        switch (option){
            case 1: System.out.println("Ingrese a:");
            a = sc.nextFloat();
            System.out.println("Ingrese b:");
            b = sc.nextFloat();
            c = a + b;
            System.out.println("La suma de "+a+" y de "+b+" es: "+c);

            case 2: System.out.println("Ingrese a:");
            a = sc.nextFloat();
            System.out.println("Ingrese b:");
            b = sc.nextFloat();
            c = a - b;
            System.out.println("La resta de "+a+" y de "+b+" es: "+c);

            case 3: System.out.println("Ingrese a:");
            a = sc.nextFloat();
            System.out.println("Ingrese b:");
            b = sc.nextFloat();
            c = a * b;
            System.out.println("La multiplicacion de "+a+" y de "+b+" es: "+c);

            case 4: System.out.println("Ingrese a:");
            a = sc.nextFloat();
            System.out.println("Ingrese b:");
            b = sc.nextFloat();
            c = a / b;
            System.out.println("La division de "+a+" y de "+b+" es: "+c);
        }
        sc.close();




    }
}