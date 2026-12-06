import java.util.Scanner;
 
public class Ej161 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NOCHES_MIN = 1, NOCHES_MAX = 30;
        final int RESERVAS = 20;
        final float PRECIO_CORTA = 45.0f, PRECIO_MEDIA = 40.0f, PRECIO_LARGA = 35.0f;
        /*Datos de entrada*/
        int huespedes = 0, noches = 0, intentos = 0;
        int nochesHuesped = 0, nochesTotales = 0, nochesGratis = 0;
        int aceptadas = 0, rechazadas = 0;
        int maxNoches = 0, minNoches = 0;
        int cortas = 0, medias = 0, largas = 0, vip = 0;
        float precioNoche = 0.0f, valorReserva = 0.0f;
        float gastoHuesped = 0.0f, ingresos = 0.0f, promedio = 0.0f;
        String tipo = "", ocupacion = "", seguir = "";
        /*Procesos y calculos*/
        do {
            nochesTotales = 0;
            aceptadas = 0;
            rechazadas = 0;
            cortas = 0;
            medias = 0;
            largas = 0;
            vip = 0;
            ingresos = 0.0f;
            maxNoches = NOCHES_MIN;
            minNoches = NOCHES_MAX;
            System.out.println("##### HOTEL - CONTROL DE RESERVAS #####");
            System.out.println("Huespedes a registrar:");
            huespedes = sc.nextInt();
            while (huespedes <= 0) {
                System.out.println("Ingrese una cantidad mayor que cero:");
                huespedes = sc.nextInt();
            }
            for (int h = 1; h <= huespedes; h++) {
                nochesHuesped = 0;
                gastoHuesped = 0.0f;
                System.out.println("\nHuesped " + h);
                for (int r = 1; r <= RESERVAS; r++) {
                    intentos = 1;
                    System.out.println("Reserva " + r + " - numero de noches:");
                    noches = sc.nextInt();
                    while (noches < NOCHES_MIN || noches > NOCHES_MAX) {
                        rechazadas++;
                        intentos++;
                        System.out.println("Solo se aceptan de 1 a 30 noches (intento " + intentos + "):");
                        noches = sc.nextInt();
                    }
                    aceptadas++;
                    nochesGratis = 0;
                    if (noches <= 3) {
                        tipo = "ESTADIA CORTA";
                        precioNoche = PRECIO_CORTA;
                        cortas++;
                    } else if (noches <= 10) {
                        tipo = "ESTADIA MEDIA";
                        precioNoche = PRECIO_MEDIA;
                        medias++;
                    } else {
                        tipo = "ESTADIA LARGA";
                        precioNoche = PRECIO_LARGA;
                        largas++;
                        if (noches >= 15) {
                            nochesGratis = 1;
                        }
                    }
                    valorReserva = (noches - nochesGratis) * precioNoche;
                    nochesHuesped += noches;
                    gastoHuesped += valorReserva;
                    if (noches > maxNoches) {
                        maxNoches = noches;
                    }
                    if (noches < minNoches) {
                        minNoches = noches;
                    }
                    System.out.printf("   %s - $%.2f%n", tipo, valorReserva);
                    if (nochesGratis == 1) {
                        System.out.println("   Promocion: 1 noche gratis");
                    }
                }
                nochesTotales += nochesHuesped;
                ingresos += gastoHuesped;
                System.out.println("Noches del huesped: " + nochesHuesped);
                System.out.printf("Total facturado al huesped: $%.2f%n", gastoHuesped);
                if (gastoHuesped >= 3000) {
                    vip++;
                    System.out.println("Categoria del huesped: VIP");
                } else {
                    System.out.println("Categoria del huesped: REGULAR");
                }
            }
            promedio = (float) nochesTotales / aceptadas;
            if (largas > cortas) {
                ocupacion = "OCUPACION PROLONGADA";
            } else if (promedio >= 5) {
                ocupacion = "OCUPACION ESTABLE";
            } else {
                ocupacion = "OCUPACION DE PASO";
            }
            /*Resultados*/
            System.out.println("\n----------- BALANCE DEL HOTEL -----------");
            System.out.println("Noches vendidas: " + nochesTotales);
            System.out.println("Reservas aceptadas: " + aceptadas);
            System.out.println("Reservas rechazadas: " + rechazadas);
            System.out.printf("Noches promedio por reserva: %.2f%n", promedio);
            System.out.println("Reserva mas larga: " + maxNoches + " noches");
            System.out.println("Reserva mas corta: " + minNoches + " noches");
            System.out.println("Cortas: " + cortas + " Medias: " + medias + " Largas: " + largas);
            System.out.println("Huespedes VIP: " + vip);
            System.out.printf("Ingresos del hotel: $%.2f%n", ingresos);
            System.out.println("Clasificacion final: " + ocupacion);
            System.out.println("\nRegistrar otro mes? (si/no):");
            seguir = sc.next();
        } while (seguir.equalsIgnoreCase("si"));
        System.out.println("Sistema de reservas cerrado.");
        sc.close();
    }
}