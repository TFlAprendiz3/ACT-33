import java.util.Scanner;
 
public class Ej158 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final float CONSUMO_MIN = 1.0f, CONSUMO_MAX = 1000.0f;
        final int LECTURAS = 20;
        final float TARIFA_BAJA = 0.08f, TARIFA_MEDIA = 0.10f, TARIFA_ALTA = 0.12f;
        /*Datos de entrada*/
        int opcion = 0, medidores = 0;
        int validas = 0, rechazadas = 0;
        int bajo = 0, medio = 0, alto = 0, alertas = 0, alertasMedidor = 0;
        float consumo = 0.0f, tarifa = 0.0f, costo = 0.0f;
        float kwhMedidor = 0.0f, costoMedidor = 0.0f, pagoMedidor = 0.0f;
        float kwhTotal = 0.0f, recaudacion = 0.0f;
        float mayor = 0.0f, menor = 0.0f, promedio = 0.0f;
        String categoria = "", clasificacion = "";
        /*Procesos y calculos*/
        do {
            System.out.println("===== CONTROL DE CONSUMO ELECTRICO =====");
            System.out.println("1. Registrar lecturas de medidores");
            System.out.println("2. Salir");
            System.out.println("Elija una opcion:");
            opcion = sc.nextInt();
            if (opcion == 1) {
                validas = 0;
                rechazadas = 0;
                bajo = 0;
                medio = 0;
                alto = 0;
                alertas = 0;
                kwhTotal = 0.0f;
                recaudacion = 0.0f;
                mayor = CONSUMO_MIN;
                menor = CONSUMO_MAX;
                System.out.println("Cuantos medidores va a registrar?:");
                medidores = sc.nextInt();
                while (medidores <= 0) {
                    System.out.println("Cantidad no valida, ingrese un numero positivo:");
                    medidores = sc.nextInt();
                }
                for (int m = 1; m <= medidores; m++) {
                    kwhMedidor = 0.0f;
                    costoMedidor = 0.0f;
                    alertasMedidor = 0;
                    System.out.println("\n>> MEDIDOR N." + m);
                    for (int lectura = 1; lectura <= LECTURAS; lectura++) {
                        System.out.println("Lectura " + lectura + " en kWh:");
                        consumo = sc.nextFloat();
                        while (consumo < CONSUMO_MIN || consumo > CONSUMO_MAX) {
                            rechazadas++;
                            System.out.println("Lectura fuera de rango (1 - 1000 kWh). Repita la lectura " + lectura + ":");
                            consumo = sc.nextFloat();
                        }
                        validas++;
                        if (consumo <= 150) {
                            tarifa = TARIFA_BAJA;
                            categoria = "BAJO";
                            bajo++;
                        } else if (consumo <= 400) {
                            tarifa = TARIFA_MEDIA;
                            categoria = "MEDIO";
                            medio++;
                        } else {
                            tarifa = TARIFA_ALTA;
                            categoria = "ALTO";
                            alto++;
                            if (consumo > 800) {
                                alertas++;
                                alertasMedidor++;
                                categoria = "ALTO - ALERTA DE SOBRECONSUMO";
                            }
                        }
                        costo = consumo * tarifa;
                        kwhMedidor += consumo;
                        costoMedidor += costo;
                        if (consumo > mayor) {
                            mayor = consumo;
                        }
                        if (consumo < menor) {
                            menor = consumo;
                        }
                        System.out.printf("   %s | costo: $%.2f%n", categoria, costo);
                    }
                    if (alertasMedidor == 0) {
                        pagoMedidor = costoMedidor * 0.95f;
                        System.out.println("Sin sobreconsumo: se aplica 5% de descuento");
                    } else {
                        pagoMedidor = costoMedidor;
                    }
                    kwhTotal += kwhMedidor;
                    recaudacion += pagoMedidor;
                    System.out.printf("Consumo del medidor %d: %.2f kWh%n", m, kwhMedidor);
                    System.out.printf("Valor a pagar: $%.2f%n", pagoMedidor);
                }
                promedio = kwhTotal / validas;
                if (alertas > 0) {
                    if (promedio > 400) {
                        clasificacion = "CONSUMO CRITICO";
                    } else {
                        clasificacion = "CONSUMO IRREGULAR";
                    }
                } else {
                    clasificacion = "CONSUMO CONTROLADO";
                }
                /*Resultados*/
                System.out.println("\n========== REPORTE ENERGETICO ==========");
                System.out.printf("Energia total registrada: %.2f kWh%n", kwhTotal);
                System.out.println("Lecturas validas: " + validas);
                System.out.println("Lecturas rechazadas: " + rechazadas);
                System.out.printf("Consumo promedio por lectura: %.2f kWh%n", promedio);
                System.out.printf("Lectura mas alta: %.2f kWh%n", mayor);
                System.out.printf("Lectura mas baja: %.2f kWh%n", menor);
                System.out.println("Lecturas BAJO: " + bajo + ", MEDIO: " + medio + ", ALTO: " + alto);
                System.out.println("Alertas de sobreconsumo: " + alertas);
                System.out.printf("Recaudacion total: $%.2f%n", recaudacion);
                System.out.println("Clasificacion final: " + clasificacion);
                System.out.println();
            } else if (opcion != 2) {
                System.out.println("Opcion incorrecta, intente otra vez.");
            }
        } while (opcion != 2);
        System.out.println("Saliendo del sistema...");
        sc.close();
    }
}