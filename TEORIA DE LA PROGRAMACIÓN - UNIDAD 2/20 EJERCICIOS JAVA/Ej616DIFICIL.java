import java.util.Scanner;
 
public class Ej616DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NOTA_MIN = 0, NOTA_MAX = 100;
        final int ESTUDIANTES = 20;
        final int APRUEBA = 70, SUPLETORIO = 50;
        /*Datos de entrada*/
        int opcion = 0, paralelos = 0, nota = 0;
        int validosParalelo = 0, invalidosParalelo = 0, validos = 0, invalidos = 0;
        int aprobadosParalelo = 0, aprobados = 0, supletorios = 0, reprobados = 0;
        int excelencias = 0, enLimite = 0, notasCero = 0;
        int sumaParalelo = 0, sumaGeneral = 0;
        int maxParalelo = 0, minParalelo = 0, maxGeneral = 0, minGeneral = 0;
        int paraleloMejorPromedio = 0, paraleloMasErrores = 0, mayorErrores = -1;
        float promedioParalelo = 0.0f, aprobacionParalelo = 0.0f, mejorPromedio = 0.0f;
        float promedioGeneral = 0.0f, porcentajeValidos = 0.0f, porcentajeAprobados = 0.0f;
        String estado = "", calificacion = "";
        boolean ingresado = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n==== CALIFICACIONES: CONTEO DE REGISTROS VALIDOS ====");
            System.out.println("1. Ingresar notas por paralelo");
            System.out.println("2. Ver conteo de registros");
            System.out.println("3. Comparar paralelos");
            System.out.println("4. Salir");
            System.out.println("Opcion:");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    validos = 0;
                    invalidos = 0;
                    aprobados = 0;
                    supletorios = 0;
                    reprobados = 0;
                    excelencias = 0;
                    enLimite = 0;
                    notasCero = 0;
                    sumaGeneral = 0;
                    mejorPromedio = -1.0f;
                    mayorErrores = -1;
                    maxGeneral = NOTA_MIN;
                    minGeneral = NOTA_MAX;
                    System.out.println("Cantidad de paralelos:");
                    paralelos = sc.nextInt();
                    while (paralelos <= 0) {
                        System.out.println("Ingrese minimo un paralelo:");
                        paralelos = sc.nextInt();
                    }
                    for (int p = 1; p <= paralelos; p++) {
                        validosParalelo = 0;
                        invalidosParalelo = 0;
                        aprobadosParalelo = 0;
                        sumaParalelo = 0;
                        maxParalelo = NOTA_MIN;
                        minParalelo = NOTA_MAX;
                        System.out.println("\n-- PARALELO " + p + " --");
                        for (int e = 1; e <= ESTUDIANTES; e++) {
                            System.out.println("Paralelo " + p + ", estudiante " + e + " - promedio:");
                            nota = sc.nextInt();
                            while (nota < NOTA_MIN || nota > NOTA_MAX) {
                                invalidos++;
                                invalidosParalelo++;
                                System.out.println("Registro invalido, no se cuenta. Ingrese una nota de 0 a 100:");
                                nota = sc.nextInt();
                            }
                            validos++;
                            validosParalelo++;
                            sumaParalelo += nota;
                            if (nota >= APRUEBA) {
                                estado = "APROBADO";
                                aprobados++;
                                aprobadosParalelo++;
                                if (nota >= 95) {
                                    excelencias++;
                                    estado = "APROBADO CON EXCELENCIA";
                                }
                            } else if (nota >= SUPLETORIO) {
                                estado = "SUPLETORIO";
                                supletorios++;
                                if (nota >= APRUEBA - 2) {
                                    enLimite++;
                                    estado = "SUPLETORIO (a punto de aprobar)";
                                }
                            } else {
                                estado = "REPROBADO";
                                reprobados++;
                                if (nota == 0) {
                                    notasCero++;
                                }
                            }
                            if (nota > maxParalelo) {
                                maxParalelo = nota;
                            }
                            if (nota < minParalelo) {
                                minParalelo = nota;
                            }
                            System.out.println("   Registro valido #" + validosParalelo + ": " + estado);
                        }
                        sumaGeneral += sumaParalelo;
                        promedioParalelo = (float) sumaParalelo / validosParalelo;
                        aprobacionParalelo = (float) aprobadosParalelo * 100 / validosParalelo;
                        if (promedioParalelo > mejorPromedio) {
                            mejorPromedio = promedioParalelo;
                            paraleloMejorPromedio = p;
                        }
                        if (invalidosParalelo > mayorErrores) {
                            mayorErrores = invalidosParalelo;
                            paraleloMasErrores = p;
                        }
                        if (maxParalelo > maxGeneral) {
                            maxGeneral = maxParalelo;
                        }
                        if (minParalelo < minGeneral) {
                            minGeneral = minParalelo;
                        }
                        System.out.println("Conteo parcial del paralelo " + p);
                        System.out.println("   Validos: " + validosParalelo + "  Invalidos: " + invalidosParalelo);
                        System.out.printf("   Promedio: %.2f  Aprobacion: %.2f%%%n", promedioParalelo, aprobacionParalelo);
                        System.out.println("   Nota mayor: " + maxParalelo + "  Nota menor: " + minParalelo);
                    }
                    promedioGeneral = (float) sumaGeneral / validos;
                    porcentajeValidos = (float) validos * 100 / (validos + invalidos);
                    porcentajeAprobados = (float) aprobados * 100 / validos;
                    if (porcentajeAprobados >= 70) {
                        calificacion = "RENDIMIENTO ALTO";
                    } else if (porcentajeAprobados >= 50) {
                        if (enLimite > 0) {
                            calificacion = "RENDIMIENTO MEDIO RECUPERABLE";
                        } else {
                            calificacion = "RENDIMIENTO MEDIO";
                        }
                    } else {
                        calificacion = "RENDIMIENTO BAJO";
                    }
                    ingresado = true;
                    break;
                case 2:
                    if (ingresado) {
                        /*Resultados*/
                        System.out.println("\n########## CONTEO GENERAL DE REGISTROS ##########");
                        System.out.println("Registros validos: " + validos);
                        System.out.println("Registros invalidos (rechazados): " + invalidos);
                        System.out.printf("Porcentaje de registros validos: %.2f%%%n", porcentajeValidos);
                        System.out.println("Aprobados: " + aprobados + "  Supletorio: " + supletorios + "  Reprobados: " + reprobados);
                        System.out.println("Con excelencia (95+): " + excelencias + "  A punto de aprobar: " + enLimite + "  Notas en cero: " + notasCero);
                        System.out.printf("Promedio general: %.2f%n", promedioGeneral);
                        System.out.println("Nota maxima: " + maxGeneral + "  Nota minima: " + minGeneral);
                        System.out.printf("Porcentaje de aprobacion: %.2f%%%n", porcentajeAprobados);
                        System.out.println("Clasificacion final: " + calificacion);
                    } else {
                        System.out.println("No se han ingresado notas.");
                    }
                    break;
                case 3:
                    if (ingresado) {
                        System.out.println("\n~~~~~ COMPARACION DE PARALELOS ~~~~~");
                        System.out.printf("Paralelo con mejor promedio: %d (%.2f)%n", paraleloMejorPromedio, mejorPromedio);
                        System.out.println("Paralelo con mas registros invalidos: " + paraleloMasErrores + " (" + mayorErrores + ")");
                    } else {
                        System.out.println("No se han ingresado notas.");
                    }
                    break;
                case 4:
                    System.out.println("Sistema de calificaciones cerrado.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 4);
        sc.close();
    }
}