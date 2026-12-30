import java.util.Scanner;

public class Coordenadas {
    public static boolean esNumero(String texto) {
        int puntos = 0;
        int digitos = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (Character.isDigit(c)) {
                digitos++;
            } else if (c == '.') {
                puntos++;
            } else if (c == '-' && i == 0) {
                // el signo negativo solo se acepta al inicio
            } else {
                return false;
            }
        }
        return digitos > 0 && puntos <= 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*Datos de entrada*/
        String entrada = "", textoX = "", textoY = "";
        float x = 0, y = 0;
        float radio = 0, angulo = 0;
        int coma = 0, conversiones = 0;
        /*Procesos y calculos*/
        System.out.println("===== CONVERSOR DE COORDENADAS =====");
        while (true) {
            System.out.println("\nIngrese las coordenadas como (x, y) o escriba salir:");
            entrada = sc.nextLine().trim();
            if (entrada.equalsIgnoreCase("salir")) {
                break;
            }
            entrada = entrada.replace(" ", "");
            coma = entrada.indexOf(',');
            if (!entrada.startsWith("(") || !entrada.endsWith(")") || coma == -1
                    || coma != entrada.lastIndexOf(',')) {
                System.out.println("Error: el formato debe ser (x, y), por ejemplo (3, 4.5)");
            } else {
                textoX = entrada.substring(1, coma);
                textoY = entrada.substring(coma + 1, entrada.length() - 1);
                if (!esNumero(textoX) || !esNumero(textoY)) {
                    System.out.println("Error: x e y deben ser numeros, por ejemplo (-2.5, 7)");
                } else {
                    x = Float.parseFloat(textoX);
                    y = Float.parseFloat(textoY);
                    radio = (float) Math.sqrt(x * x + y * y);
                    angulo = (float) Math.toDegrees(Math.atan2(y, x));
                    if (angulo < 0) {
                        angulo = angulo + 360;
                    }
                    conversiones++;
                    /*Resultados*/
                    System.out.println("Coordenada rectangular: (" + x + ", " + y + ")");
                    System.out.printf("Radio (distancia): %.2f%n", radio);
                    System.out.printf("Angulo: %.2f grados%n", angulo);
                }
            }
        }
        System.out.println("Conversiones realizadas: " + conversiones);
        System.out.println("Programa finalizado.");
        sc.close();
    }
}
