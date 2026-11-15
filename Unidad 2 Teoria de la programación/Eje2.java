import java.util.Scanner;

public class Eje2 {
   public static void main(String[] args) {

      /* Datos de entrada */

      int LARGO;
      int ANCHO;
      int ALTO;
      int volumen;
      float volumen_bono;

      Scanner sc = new Scanner(System.in);

      /* Leer datos de entrada */

      System.out.println("Ingrese el LARGO:");
      LARGO = sc.nextInt();
      System.out.println("Ingrese el ANCHO:");
      ANCHO = sc.nextInt();
      System.out.println("Ingrese el ALTO:");
      ALTO = sc.nextInt();

      /* Procesos y calculos */

      volumen = (LARGO * ANCHO * ALTO);
      volumen_bono = volumen * 1.5f;

      /* Condicionales del ejercicio */

      if (LARGO > 0 && ANCHO > 0 && ALTO > 0) {
         System.out.println("Medidas validas:");
      } else {
         System.out.println(" Medidas no validas:");
      }

      /* Resultados */

      System.out.println("El volumen del prisma es: " + volumen + " centimetros cubicos");
      System.out.printf("Y el volumen bono es: %f centimetros cubicos%n", volumen_bono);

      sc.close();
   }
}
