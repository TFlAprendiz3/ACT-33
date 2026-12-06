import java.util.Scanner;
 
public class Ej615DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int PAQUETES_MIN = 0, PAQUETES_MAX = 500;
        final int DIAS = 20;
        final int META_URBANA = 250, META_RURAL = 150;
        /*Datos de entrada*/
        int opcion = 0, rutas = 0, paquetes = 0, meta = 0;
        int aceptados = 0, rechazados = 0;
        int paquetesRuta = 0, paquetesTotal = 0, diasCumplidos = 0, diasCumplidosTotal = 0;
        int fallidos = 0, criticos = 0, excelentes = 0, enMeta = 0, bajoMeta = 0;
        int maxRuta = 0, minRuta = 0, maxGeneral = 0, minGeneral = 0;
        int rutaMasEficiente = 0, rutaMenosEficiente = 0;
        float cumplimientoRuta = 0.0f, mejorCumplimiento = 0.0f, peorCumplimiento = 0.0f;
        float promedioRuta = 0.0f, promedioGeneral = 0.0f, porcentajeGeneral = 0.0f;
        String zona = "", evaluacion = "", veredicto = "";
        boolean datosListos = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n|||||| LOGISTICA - CONTROL POR RUTAS ||||||");
            System.out.println("1. Registrar entregas por ruta");
            System.out.println("2. Ver reporte y comparacion de rutas");
            System.out.println("3. Salir");
            System.out.println("Elija 1, 2 o 3:");
            opcion = sc.nextInt();
            while (opcion < 1 || opcion > 3) {
                System.out.println("Esa opcion no existe, elija 1, 2 o 3:");
                opcion = sc.nextInt();
            }
            switch (opcion) {
                case 1:
                    aceptados = 0;
                    rechazados = 0;
                    paquetesTotal = 0;
                    diasCumplidosTotal = 0;
                    fallidos = 0;
                    criticos = 0;
                    excelentes = 0;
                    enMeta = 0;
                    bajoMeta = 0;
                    maxGeneral = PAQUETES_MIN;
                    minGeneral = PAQUETES_MAX;
                    mejorCumplimiento = -1.0f;
                    peorCumplimiento = 101.0f;
                    System.out.println("Numero de rutas:");
                    rutas = sc.nextInt();
                    while (rutas <= 0) {
                        System.out.println("Ingrese un numero de rutas positivo:");
                        rutas = sc.nextInt();
                    }
                    for (int r = 1; r <= rutas; r++) {
                        paquetesRuta = 0;
                        diasCumplidos = 0;
                        maxRuta = PAQUETES_MIN;
                        minRuta = PAQUETES_MAX;
                        if (r % 2 != 0) {
                            zona = "URBANA";
                            meta = META_URBANA;
                        } else {
                            zona = "RURAL";
                            meta = META_RURAL;
                        }
                        System.out.println("\nRUTA " + r + " - zona " + zona + ", meta " + meta + " paquetes por dia");
                        for (int d = 1; d <= DIAS; d++) {
                            System.out.println("Ruta " + r + ", dia " + d + " - paquetes entregados:");
                            paquetes = sc.nextInt();
                            while (paquetes < PAQUETES_MIN || paquetes > PAQUETES_MAX) {
                                rechazados++;
                                System.out.println("Dato no valido (0 a 500). Se conserva lo registrado, ingrese otra vez:");
                                paquetes = sc.nextInt();
                            }
                            aceptados++;
                            paquetesRuta += paquetes;
                            if (paquetes == 0) {
                                evaluacion = "SIN ENTREGAS";
                                fallidos++;
                                bajoMeta++;
                            } else if (paquetes < meta) {
                                bajoMeta++;
                                if (paquetes < meta / 2) {
                                    evaluacion = "CRITICO";
                                    criticos++;
                                } else {
                                    evaluacion = "BAJO LA META";
                                }
                            } else {
                                diasCumplidos++;
                                enMeta++;
                                if (paquetes >= meta + 100) {
                                    evaluacion = "EXCELENTE";
                                    excelentes++;
                                } else {
                                    evaluacion = "META CUMPLIDA";
                                }
                            }
                            if (paquetes > maxRuta) {
                                maxRuta = paquetes;
                            }
                            if (paquetes < minRuta) {
                                minRuta = paquetes;
                            }
                            System.out.println("   " + evaluacion);
                        }
                        paquetesTotal += paquetesRuta;
                        diasCumplidosTotal += diasCumplidos;
                        promedioRuta = (float) paquetesRuta / DIAS;
                        cumplimientoRuta = (float) diasCumplidos * 100 / DIAS;
                        if (cumplimientoRuta > mejorCumplimiento) {
                            mejorCumplimiento = cumplimientoRuta;
                            rutaMasEficiente = r;
                        }
                        if (cumplimientoRuta < peorCumplimiento) {
                            peorCumplimiento = cumplimientoRuta;
                            rutaMenosEficiente = r;
                        }
                        if (maxRuta > maxGeneral) {
                            maxGeneral = maxRuta;
                        }
                        if (minRuta < minGeneral) {
                            minGeneral = minRuta;
                        }
                        System.out.println("Parcial de la ruta " + r + " (" + zona + ")");
                        System.out.printf("   Paquetes: %d  Promedio diario: %.2f%n", paquetesRuta, promedioRuta);
                        System.out.printf("   Dias con meta cumplida: %d (%.2f%%)%n", diasCumplidos, cumplimientoRuta);
                        System.out.println("   Mejor dia: " + maxRuta + "  Peor dia: " + minRuta);
                    }
                    promedioGeneral = (float) paquetesTotal / aceptados;
                    porcentajeGeneral = (float) diasCumplidosTotal * 100 / aceptados;
                    if (porcentajeGeneral >= 75) {
                        veredicto = "DISTRIBUCION EFICIENTE";
                    } else if (porcentajeGeneral >= 50) {
                        if (fallidos > 0) {
                            veredicto = "DISTRIBUCION REGULAR CON FALLAS";
                        } else {
                            veredicto = "DISTRIBUCION REGULAR";
                        }
                    } else {
                        veredicto = "DISTRIBUCION DEFICIENTE";
                    }
                    datosListos = true;
                    break;
                case 2:
                    if (datosListos) {
                        /*Resultados*/
                        System.out.println("\n=========== REPORTE DE DISTRIBUCION ===========");
                        System.out.println("Dias aceptados: " + aceptados + "  Rechazados: " + rechazados);
                        System.out.println("Paquetes entregados: " + paquetesTotal);
                        System.out.printf("Promedio por dia: %.2f%n", promedioGeneral);
                        System.out.println("Maximo diario: " + maxGeneral + "  Minimo diario: " + minGeneral);
                        System.out.println("En meta: " + enMeta + "  Bajo meta: " + bajoMeta + "  Criticos: " + criticos + "  Sin entregas: " + fallidos + "  Excelentes: " + excelentes);
                        System.out.printf("Cumplimiento general: %.2f%%%n", porcentajeGeneral);
                        System.out.printf("Ruta mas eficiente: %d (%.2f%%)%n", rutaMasEficiente, mejorCumplimiento);
                        System.out.printf("Ruta menos eficiente: %d (%.2f%%)%n", rutaMenosEficiente, peorCumplimiento);
                        System.out.printf("Brecha entre rutas: %.2f puntos porcentuales%n", mejorCumplimiento - peorCumplimiento);
                        System.out.println("Clasificacion final: " + veredicto);
                    } else {
                        System.out.println("Registre primero las entregas.");
                    }
                    break;
                case 3:
                    System.out.println("Cerrando control logistico.");
                    break;
            }
        } while (opcion != 3);
        sc.close();
    }
}