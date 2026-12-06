import java.util.Scanner;
 
public class Ej607DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MIN = 0, MAX = 30;
        final int REGISTROS = 20;
        /*Datos de entrada*/
        int opcion = 0, grupos = 0, libros = 0;
        int totalGrupo = 0, totalGeneral = 0;
        int validos = 0, rechazados = 0;
        int mayorGrupo = 0, menorGrupo = 0, mayorGeneral = 0, menorGeneral = 0;
        int sinPrestamo = 0, bajo = 0, medio = 0, alto = 0;
        int altosGrupo = 0, masivos = 0, extremos = 0, superaAnterior = 0;
        int mejorGrupo = 0, peorGrupo = 0;
        float promedioGrupo = 0.0f, promedioAnterior = 0.0f, promedioGeneral = 0.0f;
        float mejorPromedio = 0.0f, peorPromedio = 0.0f, porcentajeAltos = 0.0f;
        String categoria = "", clasificacion = "";
        boolean hayDatos = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n====== BIBLIOTECA - SISTEMA INTEGRAL ======");
            System.out.println("1. Registrar prestamos por grupos");
            System.out.println("2. Consultar informe general");
            System.out.println("3. Salir");
            System.out.println("Seleccione una opcion:");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    totalGeneral = 0;
                    validos = 0;
                    rechazados = 0;
                    sinPrestamo = 0;
                    bajo = 0;
                    medio = 0;
                    alto = 0;
                    masivos = 0;
                    extremos = 0;
                    superaAnterior = 0;
                    mayorGeneral = MIN;
                    menorGeneral = MAX;
                    mejorPromedio = -1.0f;
                    peorPromedio = MAX + 1;
                    promedioAnterior = 0.0f;
                    System.out.println("Cantidad de grupos de lectores:");
                    grupos = sc.nextInt();
                    while (grupos <= 0) {
                        System.out.println("Debe registrar al menos un grupo:");
                        grupos = sc.nextInt();
                    }
                    for (int g = 1; g <= grupos; g++) {
                        totalGrupo = 0;
                        altosGrupo = 0;
                        mayorGrupo = MIN;
                        menorGrupo = MAX;
                        System.out.println("\n--- GRUPO " + g + " ---");
                        for (int r = 1; r <= REGISTROS; r++) {
                            System.out.println("Grupo " + g + ", registro " + r + " - libros prestados:");
                            libros = sc.nextInt();
                            while (libros < MIN || libros > MAX) {
                                rechazados++;
                                System.out.println("Valor fuera de 0-30, no se pierde lo registrado. Ingrese otra vez:");
                                libros = sc.nextInt();
                            }
                            validos++;
                            totalGrupo += libros;
                            if (libros > mayorGrupo) {
                                mayorGrupo = libros;
                            }
                            if (libros < menorGrupo) {
                                menorGrupo = libros;
                            }
                            if (libros == MIN || libros == MAX) {
                                extremos++;
                            }
                            if (libros == 0) {
                                categoria = "SIN PRESTAMO";
                                sinPrestamo++;
                            } else if (libros <= 10) {
                                categoria = "BAJO";
                                bajo++;
                            } else if (libros <= 20) {
                                categoria = "MEDIO";
                                medio++;
                            } else {
                                alto++;
                                altosGrupo++;
                                if (libros > 25) {
                                    categoria = "ALTO - MASIVO";
                                    masivos++;
                                } else {
                                    categoria = "ALTO";
                                }
                            }
                            System.out.println("   " + categoria);
                        }
                        totalGeneral += totalGrupo;
                        promedioGrupo = (float) totalGrupo / REGISTROS;
                        porcentajeAltos = (float) altosGrupo * 100 / REGISTROS;
                        if (promedioGrupo > mejorPromedio) {
                            mejorPromedio = promedioGrupo;
                            mejorGrupo = g;
                        }
                        if (promedioGrupo < peorPromedio) {
                            peorPromedio = promedioGrupo;
                            peorGrupo = g;
                        }
                        if (g > 1 && promedioGrupo > promedioAnterior) {
                            superaAnterior++;
                        }
                        if (mayorGrupo > mayorGeneral) {
                            mayorGeneral = mayorGrupo;
                        }
                        if (menorGrupo < menorGeneral) {
                            menorGeneral = menorGrupo;
                        }
                        System.out.println("Informe parcial del grupo " + g);
                        System.out.println("  Total de libros: " + totalGrupo);
                        System.out.printf("  Promedio: %.2f%n", promedioGrupo);
                        System.out.println("  Mayor: " + mayorGrupo + "  Menor: " + menorGrupo);
                        System.out.printf("  Registros altos: %.2f%%%n", porcentajeAltos);
                        promedioAnterior = promedioGrupo;
                    }
                    if (validos > 0) {
                        promedioGeneral = (float) totalGeneral / validos;
                    }
                    if (promedioGeneral > 15) {
                        clasificacion = "USO INTENSIVO DE LA BIBLIOTECA";
                    } else if (promedioGeneral > 8) {
                        if (masivos > 0) {
                            clasificacion = "USO FRECUENTE CON PICOS";
                        } else {
                            clasificacion = "USO FRECUENTE";
                        }
                    } else {
                        clasificacion = "USO OCASIONAL";
                    }
                    hayDatos = true;
                    System.out.println("\nProcesamiento terminado. Use la opcion 2 para ver el informe.");
                    break;
                case 2:
                    if (hayDatos) {
                        /*Resultados*/
                        System.out.println("\n********** INFORME GENERAL **********");
                        System.out.println("Grupos procesados: " + grupos);
                        System.out.println("Total de libros prestados: " + totalGeneral);
                        System.out.println("Registros validos: " + validos + "  Rechazados: " + rechazados);
                        System.out.printf("Promedio general: %.2f libros%n", promedioGeneral);
                        System.out.println("Maximo: " + mayorGeneral + "  Minimo: " + menorGeneral);
                        System.out.println("SIN PRESTAMO " + sinPrestamo + " | BAJO " + bajo + " | MEDIO " + medio + " | ALTO " + alto);
                        System.out.printf("Porcentaje de registros altos: %.2f%%%n", (float) alto * 100 / validos);
                        System.out.println("Prestamos masivos: " + masivos + "  Valores extremos (0 o 30): " + extremos);
                        System.out.printf("Mejor grupo: %d (%.2f)  Peor grupo: %d (%.2f)%n", mejorGrupo, mejorPromedio, peorGrupo, peorPromedio);
                        System.out.printf("Diferencia entre grupos: %.2f libros%n", mejorPromedio - peorPromedio);
                        System.out.println("Grupos que superan al anterior: " + superaAnterior);
                        System.out.println("Clasificacion final: " + clasificacion);
                    } else {
                        System.out.println("Aun no hay datos. Primero use la opcion 1.");
                    }
                    break;
                case 3:
                    System.out.println("Gracias por usar el sistema.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 3);
        sc.close();
    }
}