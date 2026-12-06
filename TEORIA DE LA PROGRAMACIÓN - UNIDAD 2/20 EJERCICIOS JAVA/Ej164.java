import java.util.Scanner;
 
public class Ej164 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NIVEL_MIN = 0, NIVEL_MAX = 100;
        final int EVALUACIONES = 20;
        /*Datos de entrada*/
        int menu = 0, participantes = 0, nivel = 0, anterior = 0;
        int primera = 0, progreso = 0;
        int sumaParticipante = 0, sumaGeneral = 0;
        int registradas = 0, invalidas = 0;
        int nivelMaximo = 0, nivelMinimo = 0;
        int mejoras = 0, retrocesos = 0, iguales = 0;
        int inicial = 0, intermedio = 0, avanzado = 0, experto = 0;
        float promedioParticipante = 0.0f, promedioGeneral = 0.0f;
        String etapa = "", diagnostico = "";
        /*Procesos y calculos*/
        do {
            System.out.println("------ ACADEMIA: PROGRESO DE APRENDIZAJE ------");
            System.out.println("1) Ingresar evaluaciones");
            System.out.println("2) Terminar");
            System.out.println("Opcion:");
            menu = sc.nextInt();
            switch (menu) {
                case 1:
                    sumaGeneral = 0;
                    registradas = 0;
                    invalidas = 0;
                    mejoras = 0;
                    retrocesos = 0;
                    iguales = 0;
                    inicial = 0;
                    intermedio = 0;
                    avanzado = 0;
                    experto = 0;
                    nivelMaximo = NIVEL_MIN;
                    nivelMinimo = NIVEL_MAX;
                    System.out.println("Participantes del curso:");
                    participantes = sc.nextInt();
                    while (participantes <= 0) {
                        System.out.println("Valor incorrecto, ingrese de nuevo:");
                        participantes = sc.nextInt();
                    }
                    for (int p = 1; p <= participantes; p++) {
                        sumaParticipante = 0;
                        anterior = -1;
                        System.out.println("\n* Participante " + p);
                        for (int e = 1; e <= EVALUACIONES; e++) {
                            System.out.println("Nivel alcanzado en la evaluacion " + e + ":");
                            nivel = sc.nextInt();
                            while (nivel < NIVEL_MIN || nivel > NIVEL_MAX) {
                                invalidas++;
                                System.out.println("El nivel va de 0 a 100, vuelva a digitar:");
                                nivel = sc.nextInt();
                            }
                            registradas++;
                            sumaParticipante += nivel;
                            if (e == 1) {
                                primera = nivel;
                            }
                            if (nivel < 40) {
                                etapa = "INICIAL";
                                inicial++;
                            } else if (nivel < 70) {
                                etapa = "INTERMEDIO";
                                intermedio++;
                            } else if (nivel < 90) {
                                etapa = "AVANZADO";
                                avanzado++;
                            } else {
                                etapa = "EXPERTO";
                                experto++;
                            }
                            if (anterior >= 0) {
                                if (nivel > anterior) {
                                    mejoras++;
                                    System.out.println("   " + etapa + " (mejoro)");
                                } else if (nivel < anterior) {
                                    retrocesos++;
                                    System.out.println("   " + etapa + " (bajo)");
                                } else {
                                    iguales++;
                                    System.out.println("   " + etapa + " (se mantuvo)");
                                }
                            } else {
                                System.out.println("   " + etapa + " (primera evaluacion)");
                            }
                            anterior = nivel;
                            if (nivel > nivelMaximo) {
                                nivelMaximo = nivel;
                            }
                            if (nivel < nivelMinimo) {
                                nivelMinimo = nivel;
                            }
                        }
                        sumaGeneral += sumaParticipante;
                        promedioParticipante = (float) sumaParticipante / EVALUACIONES;
                        progreso = anterior - primera;
                        System.out.printf("Promedio del participante: %.2f%n", promedioParticipante);
                        System.out.println("Progreso (ultima - primera): " + progreso + " puntos");
                        if (progreso > 20) {
                            System.out.println("Resultado: GRAN AVANCE");
                        } else if (progreso > 0) {
                            System.out.println("Resultado: AVANCE MODERADO");
                        } else {
                            System.out.println("Resultado: SIN AVANCE");
                        }
                    }
                    promedioGeneral = (float) sumaGeneral / registradas;
                    if (mejoras > retrocesos) {
                        if (promedioGeneral >= 70) {
                            diagnostico = "APRENDIZAJE SOBRESALIENTE";
                        } else {
                            diagnostico = "APRENDIZAJE EN CRECIMIENTO";
                        }
                    } else {
                        diagnostico = "REFORZAR CONTENIDOS";
                    }
                    /*Resultados*/
                    System.out.println("\n+++++++++ REPORTE ACADEMICO +++++++++");
                    System.out.println("Suma total de niveles: " + sumaGeneral);
                    System.out.println("Evaluaciones registradas: " + registradas);
                    System.out.println("Evaluaciones invalidas: " + invalidas);
                    System.out.printf("Nivel promedio: %.2f%n", promedioGeneral);
                    System.out.println("Nivel maximo: " + nivelMaximo + "   Nivel minimo: " + nivelMinimo);
                    System.out.println("INICIAL " + inicial + " | INTERMEDIO " + intermedio + " | AVANZADO " + avanzado + " | EXPERTO " + experto);
                    System.out.println("Mejoras: " + mejoras + "  Retrocesos: " + retrocesos + "  Sin cambio: " + iguales);
                    System.out.println("Clasificacion final: " + diagnostico);
                    break;
                case 2:
                    System.out.println("Cerrando la academia...");
                    break;
                default:
                    System.out.println("Opcion inexistente.");
            }
        } while (menu != 2);
        sc.close();
    }
}