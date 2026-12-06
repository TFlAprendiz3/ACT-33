import java.util.Scanner;

public class Palabrainversa {

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra = "";
        String res = "";
        System.out.println ("Ingrese la palabra");
        palabra = sc.next();

        for(int i = palabra.length()-1; i >= 0; i--){
            res = res+palabra.charAt(i);
        }

        System.out.println ("La palabra invertida es: "+res+" ");
        sc.close();
    }
}