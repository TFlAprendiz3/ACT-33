import java.util.Scanner;
 
public class Ej610DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int PUNTOS_MIN = 0, PUNTOS_MAX = 500;
        final int PRUEBAS = 20;
        /*Datos de entrada*/
        int opcion = -1, equipos = 0, puntos = 0, categoria = 0;
        int validas = 0, invalidas = 0;
        int puntosEquipo = 0, puntosTorneo = 0;
        int record = 0, nuevosRecords = 0, perfectas = 0, nulas = 0;
        int mejorEquipoPuntaje = 0, peorEquipoPuntaje = 0;
        int campeon = 0, puntajeCampeon = -1, ultimo = 0, puntajeUltimo = 0;
        int elite = 0, destacado = 0, competitivo = 0, basico = 0, inicial = 0;
        int sobre300 = 0, pruebasAltasEquipo = 0;
        float promedioEquipo = 0.0f, promedioTorneo = 0.0f, efectividad = 0.0f;
        String nivel = "", veredicto = "";
        boolean torneoJugado = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n**************** LIGA DEPORTIVA ****************");
            System.out.println("1 - Registrar puntuaciones de equipos");
            System.out.println("2 - Ver tabla de posiciones");
            System.out.println("3 - Ver estadisticas del torneo");
            System.out.println("0 - Salir");
            System.out.println("Digite su opcion:");
            opcion = sc.nextInt();
            if (opcion == 1) {
                validas = 0;
                invalidas = 0;
                puntosTorneo = 0;
                record = -1;
                nuevosRecords = 0;
                perfectas = 0;
                nulas = 0;
                elite = 0;
                destacado = 0;
                competitivo = 0;
                basico = 0;
                inicial = 0;
                sobre300 = 0;
                puntajeCampeon = -1;
                puntajeUltimo = PUNTOS_MAX * PRUEBAS + 1;
                System.out.println("Numero de equipos participantes:");
                equipos = sc.nextInt();
                while (equipos < 2) {
                    System.out.println("Un torneo necesita al menos 2 equipos:");
                    equipos = sc.nextInt();
                }
                for (int e = 1; e <= equipos; e++) {
                    puntosEquipo = 0;
                    pruebasAltasEquipo = 0;
                    mejorEquipoPuntaje = PUNTOS_MIN;
                    peorEquipoPuntaje = PUNTOS_MAX;
                    System.out.println("\nEQUIPO " + e);
                    for (int p = 1; p <= PRUEBAS; p++) {
                        System.out.println("Equipo " + e + " - prueba " + p + ", puntos obtenidos:");
                        puntos = sc.nextInt();
                        while (puntos < PUNTOS_MIN || puntos > PUNTOS_MAX) {
                            invalidas++;
                            System.out.println("Puntaje imposible, debe ser de 0 a 500. Corrija:");
                            puntos = sc.nextInt();
                        }
                        validas++;
                        puntosEquipo += puntos;
                        categoria = puntos / 125;
                        switch (categoria) {
                            case 0:
                                nivel = "INICIAL";
                                inicial++;
                                break;
                            case 1:
                                nivel = "BASICO";
                                basico++;
                                break;
                            case 2:
                                nivel = "COMPETITIVO";
                                competitivo++;
                                break;
                            case 3:
                                nivel = "DESTACADO";
                                destacado++;
                                break;
                            case 4:
                                nivel = "ELITE";
                                elite++;
                                break;
                        }
                        if (puntos == PUNTOS_MAX) {
                            perfectas++;
                        } else if (puntos == PUNTOS_MIN) {
                            nulas++;
                        }
                        if (puntos > 300) {
                            sobre300++;
                            pruebasAltasEquipo++;
                        }
                        if (puntos > record) {
                            record = puntos;
                            nuevosRecords++;
                            System.out.println("   " + nivel + " - NUEVO RECORD DEL TORNEO");
                        } else {
                            System.out.println("   " + nivel);
                        }
                        if (puntos > mejorEquipoPuntaje) {
                            mejorEquipoPuntaje = puntos;
                        }
                        if (puntos < peorEquipoPuntaje) {
                            peorEquipoPuntaje = puntos;
                        }
                    }
                    puntosTorneo += puntosEquipo;
                    promedioEquipo = (float) puntosEquipo / PRUEBAS;
                    efectividad = (float) pruebasAltasEquipo * 100 / PRUEBAS;
                    if (puntosEquipo > puntajeCampeon) {
                        puntajeCampeon = puntosEquipo;
                        campeon = e;
                    }
                    if (puntosEquipo < puntajeUltimo) {
                        puntajeUltimo = puntosEquipo;
                        ultimo = e;
                    }
                    System.out.println("Resumen equipo " + e + ": " + puntosEquipo + " puntos, promedio " + String.format("%.2f", promedioEquipo));
                    System.out.println("Mejor prueba " + mejorEquipoPuntaje + ", peor prueba " + peorEquipoPuntaje + ", efectividad " + String.format("%.2f", efectividad) + "%");
                }
                promedioTorneo = (float) puntosTorneo / validas;
                if (elite + destacado > validas / 2) {
                    veredicto = "TORNEO DE ALTO RENDIMIENTO";
                } else {
                    if (puntajeCampeon - puntajeUltimo < 500) {
                        veredicto = "TORNEO PAREJO";
                    } else {
                        veredicto = "TORNEO DESEQUILIBRADO";
                    }
                }
                torneoJugado = true;
            } else if (opcion == 2) {
                if (torneoJugado) {
                    System.out.println("\n----- TABLA DE POSICIONES -----");
                    System.out.println("Campeon: equipo " + campeon + " con " + puntajeCampeon + " puntos");
                    System.out.println("Ultimo lugar: equipo " + ultimo + " con " + puntajeUltimo + " puntos");
                    System.out.println("Diferencia: " + (puntajeCampeon - puntajeUltimo) + " puntos");
                } else {
                    System.out.println("Todavia no se ha jugado el torneo.");
                }
            } else if (opcion == 3) {
                if (torneoJugado) {
                    /*Resultados*/
                    System.out.println("\n========= ESTADISTICAS DEL TORNEO =========");
                    System.out.println("Pruebas validas: " + validas + "  Invalidas: " + invalidas);
                    System.out.println("Puntos acumulados: " + puntosTorneo);
                    System.out.printf("Promedio por prueba: %.2f%n", promedioTorneo);
                    System.out.println("Record del torneo: " + record + " (se supero " + nuevosRecords + " veces)");
                    System.out.println("Puntuaciones perfectas: " + perfectas + "  Pruebas en cero: " + nulas);
                    System.out.println("INICIAL " + inicial + ", BASICO " + basico + ", COMPETITIVO " + competitivo + ", DESTACADO " + destacado + ", ELITE " + elite);
                    System.out.printf("Pruebas sobre 300 puntos: %.2f%%%n", (float) sobre300 * 100 / validas);
                    System.out.println("Clasificacion final: " + veredicto);
                } else {
                    System.out.println("Todavia no se ha jugado el torneo.");
                }
            } else if (opcion != 0) {
                System.out.println("Opcion fuera del menu.");
            }
        } while (opcion != 0);
        System.out.println("Liga finalizada.");
        sc.close();
    }
}