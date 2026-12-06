import java.util.Scanner;

public class Ej165 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int ENTREGAS_MIN = 0, ENTREGAS_MAX = 500;
        final int JORNADAS = 20;
        final int META = 200;
        final float BONO_POR_DIA = 4.25f;
        /*Datos de entrada*/
        int repartidores = 0, paquetes = 0, rango = 0;
        int paquetesRepartidor = 0, paquetesEmpresa = 0;
        int diasMeta = 0, diasSinEntrega = 0;
        int aceptadas = 0, rechazadas = 0;
        int record = 0, minimo = 0, mejorRepartidor = 0, mayorEntrega = -1;
        int deficiente = 0, regular = 0, cumple = 0, sobresaliente = 0;
        float cumplimiento = 0.0f, bono = 0.0f, bonosPagados = 0.0f, promedio = 0.0f;
        boolean continuar = true;
        String respuesta = "", desempeno = "";
        /*Procesos y calculos*/
        do {
            paquetesEmpresa = 0;
            aceptadas = 0;
            rechazadas = 0;
            deficiente = 0;
            regular = 0;
            cumple = 0;
            sobresaliente = 0;
            bonosPagados = 0.0f;
            mayorEntrega = -1;
            record = ENTREGAS_MIN;
            minimo = ENTREGAS_MAX;
            System.out.println("%%%%%% CONTROL DE ENTREGAS %%%%%%");
            System.out.println("Ingrese cuantos repartidores hay:");
            repartidores = sc.nextInt();
            while (repartidores <= 0) {
                System.out.println("Debe ingresar un numero positivo:");
                repartidores = sc.nextInt();
            }
            for (int r = 1; r <= repartidores; r++) {
                paquetesRepartidor = 0;
                diasMeta = 0;
                diasSinEntrega = 0;
                System.out.println("\nRepartidor " + r + " (meta diaria: " + META + " paquetes)");
                for (int jornada = 1; jornada <= JORNADAS; jornada++) {
                    System.out.println("Paquetes entregados en la jornada " + jornada + ":");
                    paquetes = sc.nextInt();
                    while (paquetes < ENTREGAS_MIN || paquetes > ENTREGAS_MAX) {
                        rechazadas++;
                        System.out.println("Cantidad imposible (0 a 500). Corrija la jornada " + jornada + ":");
                        paquetes = sc.nextInt();
                    }
                    aceptadas++;
                    paquetesRepartidor += paquetes;
                    rango = paquetes / 100;
                    switch (rango) {
                        case 0:
                            deficiente++;
                            System.out.println("   DEFICIENTE");
                            break;
                        case 1:
                            regular++;
                            System.out.println("   REGULAR");
                            break;
                        case 2:
                            cumple++;
                            System.out.println("   CUMPLE");
                            break;
                        case 3:
                        case 4:
                        case 5:
                            sobresaliente++;
                            System.out.println("   SOBRESALIENTE");
                            break;
                    }
                    if (paquetes >= META) {
                        diasMeta++;
                    } else {
                        if (paquetes == 0) {
                            diasSinEntrega++;
                            System.out.println("   Jornada sin entregas, revisar novedad");
                        }
                    }
                    if (paquetes > record) {
                        record = paquetes;
                    }
                    if (paquetes < minimo) {
                        minimo = paquetes;
                    }
                }
                paquetesEmpresa += paquetesRepartidor;
                cumplimiento = (float) diasMeta * 100 / JORNADAS;
                if (diasMeta >= 15) {
                    bono = diasMeta * BONO_POR_DIA;
                } else {
                    bono = 0.0f;
                }
                bonosPagados += bono;
                if (paquetesRepartidor > mayorEntrega) {
                    mayorEntrega = paquetesRepartidor;
                    mejorRepartidor = r;
                }
                System.out.println("Paquetes entregados: " + paquetesRepartidor);
                System.out.println("Jornadas sin entregas: " + diasSinEntrega);
                System.out.printf("Cumplimiento de meta: %.2f%% (%d de 20 jornadas)%n", cumplimiento, diasMeta);
                System.out.printf("Bono ganado: $%.2f%n", bono);
            }
            promedio = (float) paquetesEmpresa / aceptadas;
            if (promedio >= META) {
                desempeno = "OPERACION EFICIENTE";
            } else if (promedio >= META * 0.75f) {
                desempeno = "OPERACION ACEPTABLE";
            } else {
                desempeno = "OPERACION CON RETRASOS";
            }
            /*Resultados*/
            System.out.println("\n######## REPORTE LOGISTICO ########");
            System.out.println("Paquetes entregados en total: " + paquetesEmpresa);
            System.out.println("Jornadas aceptadas: " + aceptadas + " / rechazadas: " + rechazadas);
            System.out.printf("Promedio por jornada: %.2f paquetes%n", promedio);
            System.out.println("Record de entregas: " + record + "  Minimo: " + minimo);
            System.out.println("DEFICIENTE " + deficiente + ", REGULAR " + regular + ", CUMPLE " + cumple + ", SOBRESALIENTE " + sobresaliente);
            System.out.println("Mejor repartidor: " + mejorRepartidor + " (" + mayorEntrega + " paquetes)");
            System.out.printf("Bonos pagados: $%.2f%n", bonosPagados);
            System.out.println("Clasificacion final: " + desempeno);
            System.out.println("\nRegistrar otra semana de entregas? (s/n):");
            respuesta = sc.next();
            continuar = respuesta.equalsIgnoreCase("s");
        } while (continuar);
        System.out.println("Fin del control de entregas.");
        sc.close();
    }
}