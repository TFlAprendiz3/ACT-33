import java.util.Scanner;
 
public class Ej159 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int PRIORIDAD_MIN = 1, PRIORIDAD_MAX = 100;
        final int CONTROLES = 20;
        /*Datos de entrada*/
        int pacientes = 0, prioridad = 0, nivel = 0;
        int puntosPaciente = 0, puntosTotales = 0;
        int aceptados = 0, rechazados = 0;
        int maxima = 0, minima = 0;
        int leves = 0, moderados = 0, graves = 0, criticos = 0;
        int criticosPaciente = 0, seguidos = 0, enRiesgo = 0;
        float promedioPaciente = 0.0f, promedio = 0.0f, porcentajeCriticos = 0.0f;
        String estado = "", clasificacion = "", opcion = "";
        /*Procesos y calculos*/
        do {
            puntosTotales = 0;
            aceptados = 0;
            rechazados = 0;
            leves = 0;
            moderados = 0;
            graves = 0;
            criticos = 0;
            enRiesgo = 0;
            maxima = PRIORIDAD_MIN;
            minima = PRIORIDAD_MAX;
            System.out.println("Numero de pacientes en el turno:");
            pacientes = sc.nextInt();
            while (pacientes < 1) {
                System.out.println("Debe haber minimo 1 paciente, ingrese otra vez:");
                pacientes = sc.nextInt();
            }
            for (int p = 1; p <= pacientes; p++) {
                puntosPaciente = 0;
                criticosPaciente = 0;
                seguidos = 0;
                System.out.println("\n--------- PACIENTE " + p + " ---------");
                for (int c = 1; c <= CONTROLES; c++) {
                    System.out.println("Control " + c + " - prioridad (1-100):");
                    prioridad = sc.nextInt();
                    while (prioridad < PRIORIDAD_MIN || prioridad > PRIORIDAD_MAX) {
                        rechazados++;
                        System.out.println("Prioridad no valida. Ingrese un valor de 1 a 100:");
                        prioridad = sc.nextInt();
                    }
                    aceptados++;
                    puntosPaciente += prioridad;
                    puntosTotales += prioridad;
                    if (prioridad > maxima) {
                        maxima = prioridad;
                    }
                    if (prioridad < minima) {
                        minima = prioridad;
                    }
                    nivel = (prioridad - 1) / 25;
                    switch (nivel) {
                        case 0:
                            leves++;
                            System.out.println("   Triaje VERDE (leve)");
                            break;
                        case 1:
                            moderados++;
                            System.out.println("   Triaje AMARILLO (moderado)");
                            break;
                        case 2:
                            graves++;
                            System.out.println("   Triaje NARANJA (grave)");
                            break;
                        default:
                            criticos++;
                            criticosPaciente++;
                            System.out.println("   Triaje ROJO (critico)");
                    }
                    if (nivel == 3) {
                        seguidos++;
                        if (seguidos == 3) {
                            System.out.println("   AVISO: 3 controles criticos seguidos, enviar a UCI");
                        }
                    } else {
                        seguidos = 0;
                    }
                }
                promedioPaciente = (float) puntosPaciente / CONTROLES;
                if (criticosPaciente >= 5) {
                    estado = "RIESGO ALTO";
                    enRiesgo++;
                } else {
                    if (promedioPaciente > 50) {
                        estado = "EN OBSERVACION";
                    } else {
                        estado = "ESTABLE";
                    }
                }
                System.out.printf("Promedio de prioridad: %.2f puntos%n", promedioPaciente);
                System.out.println("Controles criticos: " + criticosPaciente);
                System.out.println("Estado del paciente: " + estado);
            }
            promedio = (float) puntosTotales / aceptados;
            porcentajeCriticos = (float) criticos * 100 / aceptados;
            if (porcentajeCriticos >= 30) {
                clasificacion = "EMERGENCIA SATURADA";
            } else if (promedio > 50) {
                clasificacion = "DEMANDA ALTA";
            } else {
                clasificacion = "DEMANDA NORMAL";
            }
            /*Resultados*/
            System.out.println("\n############ REPORTE HOSPITALARIO ############");
            System.out.println("Puntos de prioridad acumulados: " + puntosTotales);
            System.out.println("Controles aceptados: " + aceptados);
            System.out.println("Controles rechazados: " + rechazados);
            System.out.printf("Prioridad promedio: %.2f%n", promedio);
            System.out.println("Prioridad maxima: " + maxima);
            System.out.println("Prioridad minima: " + minima);
            System.out.println("VERDE: " + leves + "  AMARILLO: " + moderados + "  NARANJA: " + graves + "  ROJO: " + criticos);
            System.out.printf("Porcentaje de controles criticos: %.2f%%%n", porcentajeCriticos);
            System.out.println("Pacientes en riesgo alto: " + enRiesgo);
            System.out.println("Clasificacion final: " + clasificacion);
            System.out.println("\nDesea atender otro turno? (s/n):");
            opcion = sc.next();
            while (!opcion.equalsIgnoreCase("s") && !opcion.equalsIgnoreCase("n")) {
                System.out.println("Respuesta no valida, escriba s o n:");
                opcion = sc.next();
            }
        } while (opcion.equalsIgnoreCase("s"));
        System.out.println("Fin del registro de pacientes.");
        sc.close();
    }
}