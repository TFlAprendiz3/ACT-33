import java.util.Scanner;

public class NotaFinal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final float NOTA_MIN = 0, NOTA_MAX = 10;
        final float APROBAR = 7;
        /*Datos de entrada*/
        float individual = 0, grupal = 0, evalFinal = 0;
        float notaFinal = 0;
        String nivel = "", estado = "";
        /*Procesos y calculos*/
        System.out.println("Ingrese la nota de la evaluacion individual (30%):");
        individual = Float.parseFloat(sc.next());
        while (individual < NOTA_MIN || individual > NOTA_MAX) {
            if (individual < NOTA_MIN) {
                System.out.println("Error: la nota no puede ser menor que 0.");
            } else {
                System.out.println("Error: la nota no puede ser mayor que 10.");
            }
            System.out.println("Vuelva a ingresar la nota individual:");
            individual = Float.parseFloat(sc.next());
        }
        System.out.println("Ingrese la nota del trabajo grupal (30%):");
        grupal = Float.parseFloat(sc.next());
        while (grupal < NOTA_MIN || grupal > NOTA_MAX) {
            if (grupal < NOTA_MIN) {
                System.out.println("Error: la nota no puede ser menor que 0.");
            } else {
                System.out.println("Error: la nota no puede ser mayor que 10.");
            }
            System.out.println("Vuelva a ingresar la nota grupal:");
            grupal = Float.parseFloat(sc.next());
        }
        System.out.println("Ingrese la nota de la evaluacion final (40%):");
        evalFinal = Float.parseFloat(sc.next());
        while (evalFinal < NOTA_MIN || evalFinal > NOTA_MAX) {
            if (evalFinal < NOTA_MIN) {
                System.out.println("Error: la nota no puede ser menor que 0.");
            } else {
                System.out.println("Error: la nota no puede ser mayor que 10.");
            }
            System.out.println("Vuelva a ingresar la nota de la evaluacion final:");
            evalFinal = Float.parseFloat(sc.next());
        }
        notaFinal = (individual * 30 + grupal * 30 + evalFinal * 40) / 100;
        if (notaFinal >= 9) {
            nivel = "EXCELENTE";
        } else if (notaFinal >= 8) {
            nivel = "MUY BUENO";
        } else if (notaFinal >= 7) {
            nivel = "BUENO";
        } else if (notaFinal >= 5) {
            nivel = "REGULAR";
        } else {
            nivel = "DEFICIENTE";
        }
        if (notaFinal >= APROBAR) {
            estado = "APROBADO";
        } else {
            estado = "REPROBADO";
        }
        /*Resultados*/
        System.out.println("\n******** NOTA FINAL DE LA UNIDAD 1 ********");
        System.out.println("Evaluacion individual: " + individual);
        System.out.println("Trabajo grupal: " + grupal);
        System.out.println("Evaluacion final: " + evalFinal);
        System.out.printf("Promedio ponderado: %.2f%n", notaFinal);
        System.out.println("Nivel de desempeno: " + nivel);
        System.out.println("Estado final: " + estado);
        if (notaFinal < APROBAR) {
            System.out.println("El estudiante requiere refuerzo academico");
        }
        if (notaFinal >= 9) {
            System.out.println("¡Felicitaciones! Rendimiento sobresaliente");
        }
        sc.close();
    }
}
