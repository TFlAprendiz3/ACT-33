import java.util.Scanner;
 
public class Ej612DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int HORAS_MIN = 0, HORAS_MAX = 240;
        final int REGISTROS = 20;
        final int JORNADA_MES = 160;
        final float VALOR_EXTRA = 7.25f;
        /*Datos de entrada*/
        int opcion = 0, departamentos = 0, horas = 0, extra = 0;
        int validos = 0, rechazados = 0;
        int horasDepto = 0, horasTotales = 0, extrasDepto = 0, extrasTotales = 0;
        int ausenciasDepto = 0, ausencias = 0, parciales = 0, completos = 0, sobrecargas = 0;
        int cumplenDepto = 0, cumplen = 0;
        int maxDepto = 0, minDepto = 0, maxGeneral = 0, minGeneral = 0;
        int deptoMasExtras = 0, mayorExtras = -1, deptoMasAusencias = 0, mayorAusencias = -1;
        float cumplimientoDepto = 0.0f, pagoDepto = 0.0f, pagoTotal = 0.0f;
        float promedioDepto = 0.0f, promedioGeneral = 0.0f;
        String estado = "", conclusion = "";
        boolean listo = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n/// CONTROL INTEGRAL DE ASISTENCIA ///");
            System.out.println("[1] Cargar horas por departamento");
            System.out.println("[2] Mostrar informe consolidado");
            System.out.println("[3] Terminar");
            System.out.println("Ingrese la opcion:");
            opcion = sc.nextInt();
            while (opcion < 1 || opcion > 3) {
                System.out.println("Opcion inexistente, elija entre 1 y 3:");
                opcion = sc.nextInt();
            }
            if (opcion == 1) {
                validos = 0;
                rechazados = 0;
                horasTotales = 0;
                extrasTotales = 0;
                ausencias = 0;
                parciales = 0;
                completos = 0;
                sobrecargas = 0;
                cumplen = 0;
                pagoTotal = 0.0f;
                mayorExtras = -1;
                mayorAusencias = -1;
                maxGeneral = HORAS_MIN;
                minGeneral = HORAS_MAX;
                System.out.println("Departamentos a evaluar:");
                departamentos = sc.nextInt();
                while (departamentos <= 0) {
                    System.out.println("Debe evaluar al menos un departamento:");
                    departamentos = sc.nextInt();
                }
                for (int d = 1; d <= departamentos; d++) {
                    horasDepto = 0;
                    extrasDepto = 0;
                    ausenciasDepto = 0;
                    cumplenDepto = 0;
                    maxDepto = HORAS_MIN;
                    minDepto = HORAS_MAX;
                    System.out.println("\n== DEPARTAMENTO " + d + " ==");
                    for (int r = 1; r <= REGISTROS; r++) {
                        System.out.println("Depto " + d + " - registro " + r + ", horas del mes:");
                        horas = sc.nextInt();
                        while (horas < HORAS_MIN || horas > HORAS_MAX) {
                            rechazados++;
                            System.out.println("Horas fuera de 0 a 240. Lo anterior se conserva, digite otra vez:");
                            horas = sc.nextInt();
                        }
                        validos++;
                        horasDepto += horas;
                        extra = 0;
                        if (horas == 0) {
                            estado = "AUSENCIA TOTAL";
                            ausenciasDepto++;
                        } else if (horas < JORNADA_MES) {
                            estado = "JORNADA PARCIAL";
                            parciales++;
                        } else {
                            cumplenDepto++;
                            if (horas == JORNADA_MES) {
                                estado = "JORNADA COMPLETA";
                                completos++;
                            } else {
                                extra = horas - JORNADA_MES;
                                extrasDepto += extra;
                                if (extra > 40) {
                                    estado = "SOBRECARGA";
                                    sobrecargas++;
                                } else {
                                    estado = "CON HORAS EXTRA";
                                }
                            }
                        }
                        if (horas > maxDepto) {
                            maxDepto = horas;
                        }
                        if (horas < minDepto) {
                            minDepto = horas;
                        }
                        if (extra > 0) {
                            System.out.println("   " + estado + " (" + extra + " h extra)");
                        } else {
                            System.out.println("   " + estado);
                        }
                    }
                    horasTotales += horasDepto;
                    extrasTotales += extrasDepto;
                    ausencias += ausenciasDepto;
                    cumplen += cumplenDepto;
                    promedioDepto = (float) horasDepto / REGISTROS;
                    cumplimientoDepto = (float) cumplenDepto * 100 / REGISTROS;
                    pagoDepto = extrasDepto * VALOR_EXTRA;
                    pagoTotal += pagoDepto;
                    if (extrasDepto > mayorExtras) {
                        mayorExtras = extrasDepto;
                        deptoMasExtras = d;
                    }
                    if (ausenciasDepto > mayorAusencias) {
                        mayorAusencias = ausenciasDepto;
                        deptoMasAusencias = d;
                    }
                    if (maxDepto > maxGeneral) {
                        maxGeneral = maxDepto;
                    }
                    if (minDepto < minGeneral) {
                        minGeneral = minDepto;
                    }
                    System.out.println("Informe parcial depto " + d);
                    System.out.printf("  Horas: %d  Promedio: %.2f  Max: %d  Min: %d%n", horasDepto, promedioDepto, maxDepto, minDepto);
                    System.out.printf("  Cumplimiento de jornada: %.2f%%  Ausencias: %d%n", cumplimientoDepto, ausenciasDepto);
                    System.out.printf("  Horas extra: %d  Pago extra: $%.2f%n", extrasDepto, pagoDepto);
                }
                promedioGeneral = (float) horasTotales / validos;
                if (cumplen * 100 / validos >= 70) {
                    if (sobrecargas > 3) {
                        conclusion = "CUMPLIMIENTO CON SOBRECARGA";
                    } else {
                        conclusion = "CUMPLIMIENTO SATISFACTORIO";
                    }
                } else {
                    conclusion = "CUMPLIMIENTO INSUFICIENTE";
                }
                listo = true;
            } else if (opcion == 2) {
                if (listo) {
                    /*Resultados*/
                    System.out.println("\n******* INFORME CONSOLIDADO *******");
                    System.out.println("Registros validos: " + validos + "  Rechazados: " + rechazados);
                    System.out.println("Horas totales: " + horasTotales + "  Horas extra: " + extrasTotales);
                    System.out.printf("Promedio de horas por registro: %.2f%n", promedioGeneral);
                    System.out.println("Maximo: " + maxGeneral + "  Minimo: " + minGeneral);
                    System.out.println("Ausencias " + ausencias + ", Parciales " + parciales + ", Completas " + completos + ", Sobrecargas " + sobrecargas);
                    System.out.printf("Porcentaje que cumple la jornada: %.2f%%%n", (float) cumplen * 100 / validos);
                    System.out.println("Departamento con mas horas extra: " + deptoMasExtras + " (" + mayorExtras + " h)");
                    System.out.println("Departamento con mas ausencias: " + deptoMasAusencias + " (" + mayorAusencias + ")");
                    System.out.printf("Total a pagar por horas extra: $%.2f%n", pagoTotal);
                    System.out.println("Clasificacion final: " + conclusion);
                } else {
                    System.out.println("Primero cargue las horas (opcion 1).");
                }
            }
        } while (opcion != 3);
        System.out.println("Control de asistencia finalizado.");
        sc.close();
    }
}
