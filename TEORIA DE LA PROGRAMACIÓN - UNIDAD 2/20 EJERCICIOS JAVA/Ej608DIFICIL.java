import java.util.Scanner;
 
public class Ej608DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final float KWH_MIN = 1.0f, KWH_MAX = 1000.0f;
        final int LECTURAS = 20;
        final float TARIFA_BASE = 0.09f, RECARGO_COMERCIAL = 0.02f;
        /*Datos de entrada*/
        int sectores = 0, validas = 0, rechazadas = 0;
        int bajas = 0, normales = 0, altas = 0, saltos = 0, altasSector = 0;
        int sectorMayor = 0, sectorMenor = 0;
        float kwh = 0.0f, anterior = 0.0f, tarifa = 0.0f, costo = 0.0f;
        float kwhSector = 0.0f, costoSector = 0.0f, kwhTotal = 0.0f, facturado = 0.0f;
        float picoSector = 0.0f, valleSector = 0.0f, pico = 0.0f, valle = 0.0f;
        float promedioSector = 0.0f, promedioGeneral = 0.0f;
        float mayorConsumoSector = 0.0f, menorConsumoSector = 0.0f;
        char menu = ' ';
        String tipoSector = "", nivel = "", diagnostico = "";
        boolean procesado = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n<<< SISTEMA INTEGRAL DE CONSUMO ELECTRICO >>>");
            System.out.println("R = Registrar lecturas por sector");
            System.out.println("C = Consultar reporte general");
            System.out.println("S = Salir");
            System.out.println("Ingrese una letra:");
            menu = Character.toUpperCase(sc.next().charAt(0));
            while (menu != 'R' && menu != 'C' && menu != 'S') {
                System.out.println("Letra no reconocida, use R, C o S:");
                menu = Character.toUpperCase(sc.next().charAt(0));
            }
            if (menu == 'R') {
                validas = 0;
                rechazadas = 0;
                bajas = 0;
                normales = 0;
                altas = 0;
                saltos = 0;
                kwhTotal = 0.0f;
                facturado = 0.0f;
                pico = KWH_MIN;
                valle = KWH_MAX;
                mayorConsumoSector = -1.0f;
                menorConsumoSector = KWH_MAX * LECTURAS + 1;
                System.out.println("Numero de sectores a analizar:");
                sectores = sc.nextInt();
                while (sectores <= 0) {
                    System.out.println("Ingrese un numero de sectores valido:");
                    sectores = sc.nextInt();
                }
                for (int s = 1; s <= sectores; s++) {
                    kwhSector = 0.0f;
                    costoSector = 0.0f;
                    altasSector = 0;
                    anterior = 0.0f;
                    picoSector = KWH_MIN;
                    valleSector = KWH_MAX;
                    if (s % 2 == 0) {
                        tipoSector = "COMERCIAL";
                    } else {
                        tipoSector = "RESIDENCIAL";
                    }
                    System.out.println("\n## SECTOR " + s + " (" + tipoSector + ")");
                    for (int l = 1; l <= LECTURAS; l++) {
                        System.out.println("Sector " + s + " - lectura " + l + " (kWh):");
                        kwh = sc.nextFloat();
                        while (kwh < KWH_MIN || kwh > KWH_MAX) {
                            rechazadas++;
                            System.out.println("Lectura invalida (1 a 1000 kWh), los datos anteriores se conservan. Repita:");
                            kwh = sc.nextFloat();
                        }
                        validas++;
                        if (kwh <= 200) {
                            nivel = "BAJO";
                            bajas++;
                            tarifa = TARIFA_BASE;
                        } else if (kwh <= 600) {
                            nivel = "NORMAL";
                            normales++;
                            tarifa = TARIFA_BASE + 0.02f;
                        } else {
                            nivel = "ALTO";
                            altas++;
                            altasSector++;
                            tarifa = TARIFA_BASE + 0.05f;
                        }
                        if (s % 2 == 0) {
                            tarifa = tarifa + RECARGO_COMERCIAL;
                        }
                        if (anterior > 0 && kwh > anterior * 2) {
                            saltos++;
                            nivel = nivel + " + SALTO";
                            System.out.println("   Salto brusco respecto a la lectura anterior");
                        }
                        costo = kwh * tarifa;
                        kwhSector += kwh;
                        costoSector += costo;
                        if (kwh > picoSector) {
                            picoSector = kwh;
                        }
                        if (kwh < valleSector) {
                            valleSector = kwh;
                        }
                        anterior = kwh;
                        System.out.printf("   Nivel %s, costo $%.2f%n", nivel, costo);
                    }
                    kwhTotal += kwhSector;
                    facturado += costoSector;
                    promedioSector = kwhSector / LECTURAS;
                    if (kwhSector > mayorConsumoSector) {
                        mayorConsumoSector = kwhSector;
                        sectorMayor = s;
                    }
                    if (kwhSector < menorConsumoSector) {
                        menorConsumoSector = kwhSector;
                        sectorMenor = s;
                    }
                    if (picoSector > pico) {
                        pico = picoSector;
                    }
                    if (valleSector < valle) {
                        valle = valleSector;
                    }
                    System.out.println(">> Parcial del sector " + s);
                    System.out.printf("   Consumo: %.2f kWh  Promedio: %.2f kWh%n", kwhSector, promedioSector);
                    System.out.printf("   Pico: %.2f  Valle: %.2f%n", picoSector, valleSector);
                    System.out.printf("   Facturado: $%.2f  Lecturas altas: %d%n", costoSector, altasSector);
                }
                promedioGeneral = kwhTotal / validas;
                if (altas * 100 / validas >= 25) {
                    diagnostico = "RED SOBRECARGADA";
                } else {
                    if (saltos > 2) {
                        diagnostico = "CONSUMO INESTABLE";
                    } else {
                        diagnostico = "CONSUMO ESTABLE";
                    }
                }
                procesado = true;
                System.out.println("\nLecturas guardadas. Elija C para consultar.");
            } else if (menu == 'C') {
                if (procesado) {
                    /*Resultados*/
                    System.out.println("\n%%%%%%%% REPORTE ENERGETICO GENERAL %%%%%%%%");
                    System.out.printf("Consumo total: %.2f kWh en %d sectores%n", kwhTotal, sectores);
                    System.out.println("Lecturas validas: " + validas + "   Rechazadas: " + rechazadas);
                    System.out.printf("Promedio por lectura: %.2f kWh%n", promedioGeneral);
                    System.out.printf("Lectura maxima: %.2f   Lectura minima: %.2f%n", pico, valle);
                    System.out.println("BAJO: " + bajas + "  NORMAL: " + normales + "  ALTO: " + altas);
                    System.out.printf("Porcentaje de lecturas altas: %.2f%%%n", (float) altas * 100 / validas);
                    System.out.println("Saltos bruscos detectados: " + saltos);
                    System.out.printf("Sector de mayor consumo: %d (%.2f kWh)%n", sectorMayor, mayorConsumoSector);
                    System.out.printf("Sector de menor consumo: %d (%.2f kWh)%n", sectorMenor, menorConsumoSector);
                    System.out.printf("Diferencia entre ambos: %.2f kWh%n", mayorConsumoSector - menorConsumoSector);
                    System.out.printf("Total facturado: $%.2f%n", facturado);
                    System.out.println("Clasificacion final: " + diagnostico);
                } else {
                    System.out.println("No existen lecturas registradas todavia.");
                }
            }
        } while (menu != 'S');
        System.out.println("Sistema energetico cerrado.");
        sc.close();
    }
}