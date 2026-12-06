import java.util.Scanner;
 
public class Ej160 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int PUNTAJE_MIN = 0, PUNTAJE_MAX = 500;
        final int RONDAS = 20;
        /*Datos de entrada*/
        int participantes = 0, puntos = 0, medalla = 0, continuar = 0;
        int puntosParticipante = 0, puntosTorneo = 0;
        int validos = 0, rechazados = 0;
        int mejorRonda = 0, peorRonda = 0, mejorPersonal = 0;
        int eliminados = 0, bronce = 0, plata = 0, oro = 0, perfectas = 0;
        int campeon = 0, puntajeCampeon = -1;
        float promedioParticipante = 0.0f, promedioTorneo = 0.0f;
        String nivelTorneo = "";
        /*Procesos y calculos*/
        do {
            puntosTorneo = 0;
            validos = 0;
            rechazados = 0;
            eliminados = 0;
            bronce = 0;
            plata = 0;
            oro = 0;
            perfectas = 0;
            campeon = 0;
            puntajeCampeon = -1;
            mejorRonda = PUNTAJE_MIN;
            peorRonda = PUNTAJE_MAX;
            System.out.println("**** TORNEO DEPORTIVO ****");
            System.out.println("Cantidad de participantes:");
            participantes = sc.nextInt();
            while (participantes <= 0) {
                System.out.println("Se necesita al menos un participante:");
                participantes = sc.nextInt();
            }
            for (int jugador = 1; jugador <= participantes; jugador++) {
                puntosParticipante = 0;
                mejorPersonal = PUNTAJE_MIN;
                System.out.println("\nParticipante #" + jugador);
                for (int ronda = 1; ronda <= RONDAS; ronda++) {
                    System.out.println("Puntaje de la ronda " + ronda + ":");
                    puntos = sc.nextInt();
                    while (puntos < PUNTAJE_MIN || puntos > PUNTAJE_MAX) {
                        rechazados++;
                        System.out.println("El puntaje va de 0 a 500. Ronda " + ronda + " otra vez:");
                        puntos = sc.nextInt();
                    }
                    validos++;
                    puntosParticipante += puntos;
                    if (puntos > mejorPersonal) {
                        mejorPersonal = puntos;
                    }
                    if (puntos > mejorRonda) {
                        mejorRonda = puntos;
                    }
                    if (puntos < peorRonda) {
                        peorRonda = puntos;
                    }
                    medalla = puntos / 100;
                    switch (medalla) {
                        case 0:
                            eliminados++;
                            System.out.println("   Sin medalla");
                            break;
                        case 1:
                        case 2:
                            bronce++;
                            System.out.println("   Medalla de BRONCE");
                            break;
                        case 3:
                            plata++;
                            System.out.println("   Medalla de PLATA");
                            break;
                        default:
                            oro++;
                            if (puntos == PUNTAJE_MAX) {
                                perfectas++;
                                System.out.println("   Medalla de ORO - PUNTUACION PERFECTA");
                            } else {
                                System.out.println("   Medalla de ORO");
                            }
                    }
                }
                puntosTorneo += puntosParticipante;
                promedioParticipante = (float) puntosParticipante / RONDAS;
                if (puntosParticipante > puntajeCampeon) {
                    puntajeCampeon = puntosParticipante;
                    campeon = jugador;
                }
                System.out.println("Total del participante: " + puntosParticipante + " puntos");
                System.out.printf("Promedio por ronda: %.2f%n", promedioParticipante);
                System.out.println("Mejor ronda personal: " + mejorPersonal);
                if (promedioParticipante >= 300) {
                    System.out.println("Rendimiento: ELITE");
                } else if (promedioParticipante >= 200) {
                    System.out.println("Rendimiento: COMPETITIVO");
                } else {
                    System.out.println("Rendimiento: EN FORMACION");
                }
            }
            promedioTorneo = (float) puntosTorneo / validos;
            if (oro > plata + bronce) {
                nivelTorneo = "TORNEO DE ALTO NIVEL";
            } else {
                if (promedioTorneo >= 200) {
                    nivelTorneo = "TORNEO COMPETITIVO";
                } else {
                    nivelTorneo = "TORNEO RECREATIVO";
                }
            }
            /*Resultados*/
            System.out.println("\n========= RESULTADOS DEL TORNEO =========");
            System.out.println("Puntos totales del torneo: " + puntosTorneo);
            System.out.println("Rondas validas: " + validos + "   Rondas rechazadas: " + rechazados);
            System.out.printf("Promedio general: %.2f puntos%n", promedioTorneo);
            System.out.println("Mejor ronda: " + mejorRonda + "   Peor ronda: " + peorRonda);
            System.out.println("Medallero -> ORO: " + oro + " PLATA: " + plata + " BRONCE: " + bronce + " SIN MEDALLA: " + eliminados);
            System.out.println("Puntuaciones perfectas: " + perfectas);
            System.out.println("Campeon: participante #" + campeon + " con " + puntajeCampeon + " puntos");
            System.out.println("Clasificacion final: " + nivelTorneo);
            System.out.println("\nIngrese 1 para evaluar otro torneo o 0 para terminar:");
            continuar = sc.nextInt();
        } while (continuar == 1);
        System.out.println("Torneo cerrado.");
        sc.close();
    }
}