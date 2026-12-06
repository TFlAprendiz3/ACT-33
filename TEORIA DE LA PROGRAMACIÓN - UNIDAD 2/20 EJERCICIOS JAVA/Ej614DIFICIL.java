import java.util.Scanner;
 
public class Ej614DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NIVEL_MIN = 0, NIVEL_MAX = 100;
        final int EVALUACIONES = 20;
        final int APROBACION = 70;
        /*Datos de entrada*/
        int cursos = 0, nivel = 0, anterior = 0, primerNivel = 0, avance = 0;
        int registradas = 0, rechazadas = 0;
        int sumaCurso = 0, sumaTotal = 0, aprobadasCurso = 0, aprobadasTotal = 0;
        int mejorasCurso = 0, mejoras = 0, caidas = 0, rachaMejora = 0, rachaMaxima = 0;
        int basico = 0, enDesarrollo = 0, logrado = 0, destacado = 0;
        int maxCurso = 0, minCurso = 0, maxGeneral = 0, minGeneral = 0;
        int cursoMejor = 0, cursoProgreso = 0, mayorAvance = -101;
        float promedioCurso = 0.0f, aprobacionCurso = 0.0f, mejorAprobacion = -1.0f;
        float promedioGeneral = 0.0f;
        String opcion = "", logro = "", resultado = "";
        boolean evaluado = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n>>> ACADEMIA - SEGUIMIENTO POR CURSOS <<<");
            System.out.println("1 = Evaluar cursos");
            System.out.println("2 = Consultar resultados");
            System.out.println("3 = Finalizar");
            System.out.println("Escriba el numero de la opcion:");
            opcion = sc.next();
            if (opcion.equals("1")) {
                registradas = 0;
                rechazadas = 0;
                sumaTotal = 0;
                aprobadasTotal = 0;
                mejoras = 0;
                caidas = 0;
                rachaMaxima = 0;
                basico = 0;
                enDesarrollo = 0;
                logrado = 0;
                destacado = 0;
                mejorAprobacion = -1.0f;
                mayorAvance = -101;
                maxGeneral = NIVEL_MIN;
                minGeneral = NIVEL_MAX;
                System.out.println("Cursos a evaluar:");
                cursos = sc.nextInt();
                while (cursos <= 0) {
                    System.out.println("Debe haber por lo menos un curso:");
                    cursos = sc.nextInt();
                }
                for (int c = 1; c <= cursos; c++) {
                    sumaCurso = 0;
                    aprobadasCurso = 0;
                    mejorasCurso = 0;
                    rachaMejora = 0;
                    anterior = -1;
                    maxCurso = NIVEL_MIN;
                    minCurso = NIVEL_MAX;
                    System.out.println("\n~ CURSO " + c + " ~");
                    for (int e = 1; e <= EVALUACIONES; e++) {
                        System.out.println("Curso " + c + ", evaluacion " + e + " - nivel alcanzado:");
                        nivel = sc.nextInt();
                        while (nivel < NIVEL_MIN || nivel > NIVEL_MAX) {
                            rechazadas++;
                            System.out.println("Nivel incorrecto (0-100). Escriba de nuevo:");
                            nivel = sc.nextInt();
                        }
                        registradas++;
                        sumaCurso += nivel;
                        if (e == 1) {
                            primerNivel = nivel;
                        }
                        if (nivel >= APROBACION) {
                            aprobadasCurso++;
                            if (nivel >= 90) {
                                logro = "DESTACADO";
                                destacado++;
                            } else {
                                logro = "LOGRADO";
                                logrado++;
                            }
                        } else {
                            if (nivel >= 50) {
                                logro = "EN DESARROLLO";
                                enDesarrollo++;
                            } else {
                                logro = "BASICO";
                                basico++;
                            }
                        }
                        if (anterior != -1 && nivel > anterior) {
                            mejorasCurso++;
                            rachaMejora++;
                            if (rachaMejora > rachaMaxima) {
                                rachaMaxima = rachaMejora;
                            }
                        } else {
                            if (anterior != -1 && nivel < anterior) {
                                caidas++;
                            }
                            rachaMejora = 0;
                        }
                        anterior = nivel;
                        if (nivel > maxCurso) {
                            maxCurso = nivel;
                        }
                        if (nivel < minCurso) {
                            minCurso = nivel;
                        }
                        System.out.println("   " + logro);
                    }
                    sumaTotal += sumaCurso;
                    aprobadasTotal += aprobadasCurso;
                    mejoras += mejorasCurso;
                    promedioCurso = (float) sumaCurso / EVALUACIONES;
                    aprobacionCurso = (float) aprobadasCurso * 100 / EVALUACIONES;
                    avance = anterior - primerNivel;
                    if (aprobacionCurso > mejorAprobacion) {
                        mejorAprobacion = aprobacionCurso;
                        cursoMejor = c;
                    }
                    if (avance > mayorAvance) {
                        mayorAvance = avance;
                        cursoProgreso = c;
                    }
                    if (maxCurso > maxGeneral) {
                        maxGeneral = maxCurso;
                    }
                    if (minCurso < minGeneral) {
                        minGeneral = minCurso;
                    }
                    System.out.println("Resultados parciales del curso " + c);
                    System.out.printf("   Promedio %.2f | Aprobacion %.2f%% | Avance %d puntos%n", promedioCurso, aprobacionCurso, avance);
                    System.out.println("   Nivel mas alto " + maxCurso + ", mas bajo " + minCurso + ", mejoras " + mejorasCurso);
                }
                promedioGeneral = (float) sumaTotal / registradas;
                if (aprobadasTotal * 100 / registradas >= 75) {
                    resultado = "PROGRAMA EXITOSO";
                } else if (mejoras > caidas) {
                    resultado = "PROGRAMA EN MEJORA";
                } else {
                    resultado = "PROGRAMA POR REFORZAR";
                }
                evaluado = true;
            } else if (opcion.equals("2")) {
                if (evaluado) {
                    /*Resultados*/
                    System.out.println("\n========== RESULTADOS ACADEMICOS ==========");
                    System.out.println("Evaluaciones registradas: " + registradas + "  Rechazadas: " + rechazadas);
                    System.out.printf("Promedio general: %.2f%n", promedioGeneral);
                    System.out.println("Nivel maximo: " + maxGeneral + "  Nivel minimo: " + minGeneral);
                    System.out.println("BASICO " + basico + " | EN DESARROLLO " + enDesarrollo + " | LOGRADO " + logrado + " | DESTACADO " + destacado);
                    System.out.printf("Porcentaje de aprobacion: %.2f%%%n", (float) aprobadasTotal * 100 / registradas);
                    System.out.println("Mejoras: " + mejoras + "  Caidas: " + caidas + "  Mejor racha de mejora: " + rachaMaxima);
                    System.out.printf("Curso con mejor aprobacion: %d (%.2f%%)%n", cursoMejor, mejorAprobacion);
                    System.out.println("Curso con mayor avance: " + cursoProgreso + " (" + mayorAvance + " puntos)");
                    System.out.println("Clasificacion final: " + resultado);
                } else {
                    System.out.println("Aun no se ha evaluado ningun curso.");
                }
            } else if (!opcion.equals("3")) {
                System.out.println("Opcion desconocida.");
            }
        } while (!opcion.equals("3"));
        System.out.println("Seguimiento academico finalizado.");
        sc.close();
    }
}