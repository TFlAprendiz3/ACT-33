import java.util.Scanner;
 
public class Ej609DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int PRIORIDAD_MIN = 1, PRIORIDAD_MAX = 100;
        final int ATENCIONES = 20;
        /*Datos de entrada*/
        int opcion = 0, areas = 0, prioridad = 0, nivel = 0, espera = 0;
        int aceptadas = 0, rechazadas = 0, puntosArea = 0, puntosTotal = 0;
        int esperaArea = 0, esperaTotal = 0;
        int verdes = 0, amarillos = 0, naranjas = 0, rojos = 0, rojosArea = 0;
        int consecutivos = 0, alertasUci = 0, extremos = 0;
        int maxArea = 0, minArea = 0, maxGeneral = 0, minGeneral = 0;
        int areaMasCritica = 0, mayorRojos = -1, areaMasLenta = 0;
        float promedioArea = 0.0f, esperaPromedioArea = 0.0f, mayorEspera = -1.0f;
        float promedioGeneral = 0.0f, porcentajeRojos = 0.0f;
        String color = "", estadoArea = "", estadoHospital = "";
        boolean hayRegistros = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n+---------- HOSPITAL: SISTEMA DE TRIAJE ----------+");
            System.out.println("1. Registrar atenciones por area");
            System.out.println("2. Reporte general");
            System.out.println("3. Comparar areas");
            System.out.println("4. Salir");
            System.out.println("Opcion elegida:");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    aceptadas = 0;
                    rechazadas = 0;
                    puntosTotal = 0;
                    esperaTotal = 0;
                    verdes = 0;
                    amarillos = 0;
                    naranjas = 0;
                    rojos = 0;
                    alertasUci = 0;
                    extremos = 0;
                    mayorRojos = -1;
                    mayorEspera = -1.0f;
                    maxGeneral = PRIORIDAD_MIN;
                    minGeneral = PRIORIDAD_MAX;
                    System.out.println("Cuantas areas de atencion?:");
                    areas = sc.nextInt();
                    while (areas < 1) {
                        System.out.println("Debe existir minimo un area:");
                        areas = sc.nextInt();
                    }
                    for (int a = 1; a <= areas; a++) {
                        puntosArea = 0;
                        esperaArea = 0;
                        rojosArea = 0;
                        consecutivos = 0;
                        maxArea = PRIORIDAD_MIN;
                        minArea = PRIORIDAD_MAX;
                        System.out.println("\n>>> AREA " + a);
                        for (int t = 1; t <= ATENCIONES; t++) {
                            System.out.println("Area " + a + ", atencion " + t + " - prioridad:");
                            prioridad = sc.nextInt();
                            while (prioridad < PRIORIDAD_MIN || prioridad > PRIORIDAD_MAX) {
                                rechazadas++;
                                System.out.println("Prioridad fuera de 1-100, reingrese (no se pierden los datos):");
                                prioridad = sc.nextInt();
                            }
                            aceptadas++;
                            puntosArea += prioridad;
                            if (prioridad == PRIORIDAD_MIN || prioridad == PRIORIDAD_MAX) {
                                extremos++;
                            }
                            nivel = (prioridad - 1) / 25;
                            switch (nivel) {
                                case 0:
                                    color = "VERDE";
                                    espera = 120;
                                    verdes++;
                                    break;
                                case 1:
                                    color = "AMARILLO";
                                    espera = 60;
                                    amarillos++;
                                    break;
                                case 2:
                                    color = "NARANJA";
                                    espera = 15;
                                    naranjas++;
                                    break;
                                default:
                                    color = "ROJO";
                                    espera = 0;
                                    rojos++;
                                    rojosArea++;
                            }
                            if (nivel == 3) {
                                consecutivos++;
                                if (consecutivos == 3) {
                                    alertasUci++;
                                    System.out.println("   ALERTA: tres casos rojos seguidos en el area " + a);
                                }
                            } else {
                                consecutivos = 0;
                            }
                            esperaArea += espera;
                            if (prioridad > maxArea) {
                                maxArea = prioridad;
                            }
                            if (prioridad < minArea) {
                                minArea = prioridad;
                            }
                            System.out.println("   " + color + " - espera estimada " + espera + " min");
                        }
                        puntosTotal += puntosArea;
                        esperaTotal += esperaArea;
                        promedioArea = (float) puntosArea / ATENCIONES;
                        esperaPromedioArea = (float) esperaArea / ATENCIONES;
                        if (rojosArea > mayorRojos) {
                            mayorRojos = rojosArea;
                            areaMasCritica = a;
                        }
                        if (esperaPromedioArea > mayorEspera) {
                            mayorEspera = esperaPromedioArea;
                            areaMasLenta = a;
                        }
                        if (maxArea > maxGeneral) {
                            maxGeneral = maxArea;
                        }
                        if (minArea < minGeneral) {
                            minGeneral = minArea;
                        }
                        if (rojosArea >= 6) {
                            estadoArea = "AREA EN EMERGENCIA";
                        } else if (promedioArea > 50) {
                            estadoArea = "AREA CON ALTA DEMANDA";
                        } else {
                            estadoArea = "AREA ESTABLE";
                        }
                        System.out.println("Parcial area " + a + ": promedio " + String.format("%.2f", promedioArea) + ", rojos " + rojosArea + ", espera media " + String.format("%.2f", esperaPromedioArea) + " min");
                        System.out.println("Rango de prioridad: " + minArea + " - " + maxArea + " | " + estadoArea);
                    }
                    promedioGeneral = (float) puntosTotal / aceptadas;
                    porcentajeRojos = (float) rojos * 100 / aceptadas;
                    if (porcentajeRojos >= 30) {
                        estadoHospital = "HOSPITAL EN ALERTA";
                    } else if (alertasUci > 0) {
                        estadoHospital = "VIGILANCIA DE UCI";
                    } else {
                        estadoHospital = "OPERACION NORMAL";
                    }
                    hayRegistros = true;
                    break;
                case 2:
                    if (!hayRegistros) {
                        System.out.println("Registre atenciones antes de pedir el reporte.");
                    } else {
                        /*Resultados*/
                        System.out.println("\n========== REPORTE GENERAL DE TRIAJE ==========");
                        System.out.println("Atenciones aceptadas: " + aceptadas + "   Rechazadas: " + rechazadas);
                        System.out.println("Puntos de prioridad totales: " + puntosTotal);
                        System.out.printf("Prioridad promedio: %.2f%n", promedioGeneral);
                        System.out.println("Prioridad maxima: " + maxGeneral + "   minima: " + minGeneral);
                        System.out.println("VERDE " + verdes + " | AMARILLO " + amarillos + " | NARANJA " + naranjas + " | ROJO " + rojos);
                        System.out.printf("Porcentaje de casos rojos: %.2f%%%n", porcentajeRojos);
                        System.out.printf("Espera promedio general: %.2f min%n", (float) esperaTotal / aceptadas);
                        System.out.println("Alertas de UCI: " + alertasUci + "   Valores extremos (1 o 100): " + extremos);
                        System.out.println("Clasificacion final: " + estadoHospital);
                    }
                    break;
                case 3:
                    if (!hayRegistros) {
                        System.out.println("No hay areas para comparar.");
                    } else {
                        System.out.println("\n----- COMPARACION ENTRE AREAS -----");
                        System.out.println("Area con mas casos rojos: " + areaMasCritica + " (" + mayorRojos + " casos)");
                        System.out.printf("Area con mayor espera media: %d (%.2f min)%n", areaMasLenta, mayorEspera);
                    }
                    break;
                case 4:
                    System.out.println("Saliendo del sistema de triaje.");
                    break;
                default:
                    System.out.println("Esa opcion no existe.");
            }
        } while (opcion != 4);
        sc.close();
    }
}