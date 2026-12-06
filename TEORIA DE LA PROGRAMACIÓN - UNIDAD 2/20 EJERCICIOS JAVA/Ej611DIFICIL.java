import java.util.Scanner;
 
public class Ej611DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NOCHES_MIN = 1, NOCHES_MAX = 30;
        final int RESERVAS = 20;
        final float TARIFA_ALTA = 60.0f, TARIFA_BAJA = 45.0f;
        /*Datos de entrada*/
        int temporadas = 0, noches = 0;
        int aceptadas = 0, rechazadas = 0;
        int nochesTemporada = 0, nochesTotales = 0;
        int express = 0, estandar = 0, extendida = 0, residencial = 0, conDescuento = 0;
        int maxNoches = 0, minNoches = 0, maxTemp = 0, minTemp = 0;
        int mejorTemporada = 0, peorTemporada = 0;
        float tarifa = 0.0f, valor = 0.0f, descuento = 0.0f;
        float ingresoTemporada = 0.0f, ingresoTotal = 0.0f;
        float mejorIngreso = 0.0f, peorIngreso = 0.0f, ocupacion = 0.0f, promedio = 0.0f;
        char eleccion = ' ';
        String tipo = "", balance = "";
        boolean conDatos = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n.oO HOTEL - GESTION POR TEMPORADAS Oo.");
            System.out.println("A) Registrar reservas por temporada");
            System.out.println("B) Ver balance general");
            System.out.println("C) Cerrar sistema");
            System.out.println("Escoja A, B o C:");
            eleccion = sc.next().charAt(0);
            eleccion = Character.toUpperCase(eleccion);
            switch (eleccion) {
                case 'A':
                    aceptadas = 0;
                    rechazadas = 0;
                    nochesTotales = 0;
                    ingresoTotal = 0.0f;
                    express = 0;
                    estandar = 0;
                    extendida = 0;
                    residencial = 0;
                    conDescuento = 0;
                    maxNoches = NOCHES_MIN;
                    minNoches = NOCHES_MAX;
                    mejorIngreso = -1.0f;
                    peorIngreso = 999999.0f;
                    System.out.println("Cuantas temporadas desea registrar?:");
                    temporadas = sc.nextInt();
                    while (temporadas <= 0) {
                        System.out.println("Escriba un numero de temporadas mayor a 0:");
                        temporadas = sc.nextInt();
                    }
                    for (int t = 1; t <= temporadas; t++) {
                        nochesTemporada = 0;
                        ingresoTemporada = 0.0f;
                        maxTemp = NOCHES_MIN;
                        minTemp = NOCHES_MAX;
                        if (t == 1) {
                            tarifa = TARIFA_ALTA;
                            System.out.println("\nTEMPORADA " + t + " (ALTA - $60 por noche)");
                        } else {
                            tarifa = TARIFA_BAJA;
                            System.out.println("\nTEMPORADA " + t + " (BAJA - $45 por noche)");
                        }
                        for (int r = 1; r <= RESERVAS; r++) {
                            System.out.println("Temporada " + t + ", reserva " + r + " - noches:");
                            noches = sc.nextInt();
                            while (noches < NOCHES_MIN || noches > NOCHES_MAX) {
                                rechazadas++;
                                System.out.println("Reserva invalida (1 a 30 noches). Ingrese nuevamente:");
                                noches = sc.nextInt();
                            }
                            aceptadas++;
                            nochesTemporada += noches;
                            valor = noches * tarifa;
                            descuento = 0.0f;
                            if (noches <= 2) {
                                tipo = "EXPRESS";
                                express++;
                            } else if (noches <= 6) {
                                tipo = "ESTANDAR";
                                estandar++;
                            } else {
                                if (noches <= 14) {
                                    tipo = "EXTENDIDA";
                                    extendida++;
                                    descuento = valor * 0.10f;
                                } else {
                                    tipo = "RESIDENCIAL";
                                    residencial++;
                                    descuento = valor * 0.20f;
                                }
                                conDescuento++;
                            }
                            valor = valor - descuento;
                            ingresoTemporada += valor;
                            if (noches > maxTemp) {
                                maxTemp = noches;
                            }
                            if (noches < minTemp) {
                                minTemp = noches;
                            }
                            System.out.printf("   %s: $%.2f (descuento $%.2f)%n", tipo, valor, descuento);
                        }
                        nochesTotales += nochesTemporada;
                        ingresoTotal += ingresoTemporada;
                        ocupacion = (float) nochesTemporada * 100 / (RESERVAS * NOCHES_MAX);
                        if (ingresoTemporada > mejorIngreso) {
                            mejorIngreso = ingresoTemporada;
                            mejorTemporada = t;
                        }
                        if (ingresoTemporada < peorIngreso) {
                            peorIngreso = ingresoTemporada;
                            peorTemporada = t;
                        }
                        if (maxTemp > maxNoches) {
                            maxNoches = maxTemp;
                        }
                        if (minTemp < minNoches) {
                            minNoches = minTemp;
                        }
                        System.out.println("Parcial temporada " + t + ": " + nochesTemporada + " noches, ingreso $" + String.format("%.2f", ingresoTemporada));
                        System.out.println("Estadia mas larga " + maxTemp + ", mas corta " + minTemp + ", ocupacion " + String.format("%.2f", ocupacion) + "%");
                    }
                    promedio = (float) nochesTotales / aceptadas;
                    if (residencial + extendida > express + estandar) {
                        balance = "HOTEL DE ESTADIAS LARGAS";
                    } else if (promedio >= 4) {
                        balance = "HOTEL EQUILIBRADO";
                    } else {
                        balance = "HOTEL DE PASO";
                    }
                    conDatos = true;
                    break;
                case 'B':
                    if (conDatos) {
                        /*Resultados*/
                        System.out.println("\n=============== BALANCE GENERAL ===============");
                        System.out.println("Reservas aceptadas: " + aceptadas + "  Rechazadas: " + rechazadas);
                        System.out.println("Noches vendidas: " + nochesTotales);
                        System.out.printf("Promedio de noches por reserva: %.2f%n", promedio);
                        System.out.println("Estadia maxima: " + maxNoches + "  minima: " + minNoches);
                        System.out.println("EXPRESS " + express + " | ESTANDAR " + estandar + " | EXTENDIDA " + extendida + " | RESIDENCIAL " + residencial);
                        System.out.printf("Reservas con descuento: %d (%.2f%%)%n", conDescuento, (float) conDescuento * 100 / aceptadas);
                        System.out.printf("Ingreso total: $%.2f%n", ingresoTotal);
                        System.out.printf("Mejor temporada: %d ($%.2f)  Peor: %d ($%.2f)%n", mejorTemporada, mejorIngreso, peorTemporada, peorIngreso);
                        System.out.printf("Diferencia de ingresos: $%.2f%n", mejorIngreso - peorIngreso);
                        System.out.println("Clasificacion final: " + balance);
                    } else {
                        System.out.println("Sin reservas registradas.");
                    }
                    break;
                case 'C':
                    System.out.println("Sistema hotelero cerrado.");
                    break;
                default:
                    System.out.println("Solo se permiten las letras A, B o C.");
            }
        } while (eleccion != 'C');
        sc.close();
    }
}