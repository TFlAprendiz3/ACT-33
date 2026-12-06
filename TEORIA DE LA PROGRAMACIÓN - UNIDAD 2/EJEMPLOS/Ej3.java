import java.util.Scanner;

public class Ej3{
    public static void main (Strin[] args){
        Scanner datos = new Scanner(System.in);
        Ej3 convec = new Ej3();

        System.out.println("Ingrese el vector x: ");
        String vector1 = datos.nextLine();
        System.out.println("Ingrese el vector y: ");
        String vector2 = datos.nextLine();
        float x = convec.obtvector (vector1, 1);
        float y = convec.obtvector (vector2, 1);
        float r = (float) Math.sqrt(x * x + y * y);

        System.out.println("Magnitud r = "+ Math.round(r * 100) / 100f);
        System.out.println("Rumbo = " + convec.calcrum(x, y));
        datos.close();
    }
}