import java.util.Scanner;
 
public class Ej166 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NOTA_MIN = 0, NOTA_MAX = 100;
        final int ASIGNATURAS = 20;
        final int NOTA_APROBACION = 70;
        /*Datos de entrada*/
        int estudiantes = 0, nota = 0, intentos = 0;
        int validos = 0, invalidos = 0, validosEstudiante = 0;
        int aprobadas = 0, supletorios = 0, reprobadas = 0;
        int aprobadasEstudiante = 0, reprobadasEstudiante = 0;
        int notasPerfectas = 0, notasCero = 0, conIntentos = 0;
        int sumaNotas = 0, sumaEstudiante = 0, mejorNota = 0, peorNota = 0;
        float promedioEstudiante = 0.0f, promedioCurso = 0.0f, porcentajeAprobacion = 0.0f;
        String situacion = "", rendimiento = "", otroParalelo = "";
        /*Procesos y calculos*/
        do {
            validos = 0;
            invalidos = 0;
            aprobadas = 0;
            supletorios = 0;
            reprobadas = 0;
            notasPerfectas = 0;
            notasCero = 0;
            conIntentos = 0;
            sumaNotas = 0;
            mejorNota = NOTA_MIN;
            peorNota = NOTA_MAX;
            System.out.println("[[ SISTEMA DE CALIFICACIONES ]]");
            System.out.println("Estudiantes del paralelo:");
            estudiantes = sc.nextInt();
            while (estudiantes <= 0) {
                System.out.println("Ingrese al menos un estudiante:");
                estudiantes = sc.nextInt();
            }
            for (int est = 1; est <= estudiantes; est++) {
                validosEstudiante = 0;
                aprobadasEstudiante = 0;
                reprobadasEstudiante = 0;
                sumaEstudiante = 0;
                System.out.println("\nEstudiante " + est);
                for (int asig = 1; asig <= ASIGNATURAS; asig++) {
                    intentos = 0;
                    System.out.println("Promedio de la asignatura " + asig + ":");
                    nota = sc.nextInt();
                    while (nota < NOTA_MIN || nota > NOTA_MAX) {
                        invalidos++;
                        intentos++;
                        System.out.println("Nota invalida (0-100). Intento " + intentos + ", ingrese otra vez:");
                        nota = sc.nextInt();
                    }
                    if (intentos > 0) {
                        conIntentos++;
                    }
                    validos++;
                    validosEstudiante++;
                    sumaEstudiante += nota;
                    if (nota >= NOTA_APROBACION) {
                        aprobadas++;
                        aprobadasEstudiante++;
                        if (nota == NOTA_MAX) {
                            notasPerfectas++;
                            System.out.println("   APROBADA con nota perfecta");
                        } else {
                            System.out.println("   APROBADA");
                        }
                    } else if (nota >= 50) {
                        supletorios++;
                        System.out.println("   SUPLETORIO");
                    } else {
                        reprobadas++;
                        reprobadasEstudiante++;
                        if (nota == 0) {
                            notasCero++;
                        }
                        System.out.println("   REPROBADA");
                    }
                    if (nota > mejorNota) {
                        mejorNota = nota;
                    }
                    if (nota < peorNota) {
                        peorNota = nota;
                    }
                }
                sumaNotas += sumaEstudiante;
                promedioEstudiante = (float) sumaEstudiante / validosEstudiante;
                if (reprobadasEstudiante >= 5) {
                    situacion = "PIERDE EL CICLO";
                } else {
                    if (promedioEstudiante >= NOTA_APROBACION) {
                        situacion = "APRUEBA EL CICLO";
                    } else {
                        situacion = "RINDE SUPLETORIOS";
                    }
                }
                System.out.println("Notas validas contadas: " + validosEstudiante);
                System.out.printf("Promedio del estudiante: %.2f%n", promedioEstudiante);
                System.out.println("Aprobadas: " + aprobadasEstudiante + "  Reprobadas: " + reprobadasEstudiante);
                System.out.println("Situacion: " + situacion);
            }
            promedioCurso = (float) sumaNotas / validos;
            porcentajeAprobacion = (float) aprobadas * 100 / validos;
            if (porcentajeAprobacion >= 80) {
                rendimiento = "RENDIMIENTO ALTO";
            } else if (porcentajeAprobacion >= 60) {
                rendimiento = "RENDIMIENTO MEDIO";
            } else {
                rendimiento = "RENDIMIENTO BAJO";
            }
            /*Resultados*/
            System.out.println("\n========== CONTEO DE REGISTROS ==========");
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros invalidos: " + invalidos);
            System.out.println("Asignaturas que necesitaron reingreso: " + conIntentos);
            System.out.println("Suma de notas: " + sumaNotas);
            System.out.printf("Promedio del paralelo: %.2f%n", promedioCurso);
            System.out.println("Mejor nota: " + mejorNota + "   Peor nota: " + peorNota);
            System.out.println("Aprobadas: " + aprobadas + "  Supletorio: " + supletorios + "  Reprobadas: " + reprobadas);
            System.out.println("Notas perfectas (100): " + notasPerfectas + "  Notas en cero: " + notasCero);
            System.out.printf("Porcentaje de aprobacion: %.2f%%%n", porcentajeAprobacion);
            System.out.println("Clasificacion final: " + rendimiento);
            System.out.println("\nCalificar otro paralelo? (s/n):");
            otroParalelo = sc.next();
        } while (otroParalelo.equalsIgnoreCase("s"));
        System.out.println("Calificaciones registradas.");
        sc.close();
    }
}