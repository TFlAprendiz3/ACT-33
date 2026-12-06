import java.util.Scanner;
 
public class Ej157 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int LIBROS_MIN = 0, LIBROS_MAX = 30;
        final int DIAS = 20;
        /*Datos de entrada*/
        int lectores = 0, libros = 0;
        int totalGeneral = 0, totalLector = 0;
        int validos = 0, rechazados = 0;
        int mayor = 0, menor = 0;
        int bajo = 0, medio = 0, alto = 0;
        int diasSinPrestamo = 0, prestamosMasivos = 0;
        int lectorTop = 0, maxLector = -1;
        float promedio = 0.0f, promedioLector = 0.0f;
        String nivelLector = "", clasificacion = "";
        char respuesta;
        /*Procesos y calculos*/
        do {
            totalGeneral = 0;
            validos = 0;
            rechazados = 0;
            bajo = 0;
            medio = 0;
            alto = 0;
            prestamosMasivos = 0;
            lectorTop = 0;
            maxLector = -1;
            mayor = LIBROS_MIN;
            menor = LIBROS_MAX;
            System.out.println("Ingrese el numero de lectores a registrar:");
            lectores = sc.nextInt();
            while (lectores <= 0) {
                System.out.println("Debe existir al menos un lector. Ingrese de nuevo:");
                lectores = sc.nextInt();
            }
            for (int i = 1; i <= lectores; i++) {
                totalLector = 0;
                diasSinPrestamo = 0;
                System.out.println("\n=== LECTOR " + i + " ===");
                for (int dia = 1; dia <= DIAS; dia++) {
                    System.out.println("Dia " + dia + " - libros prestados:");
                    libros = sc.nextInt();
                    while (libros < LIBROS_MIN || libros > LIBROS_MAX) {
                        if (libros < LIBROS_MIN) {
                            System.out.println("Error: la cantidad no puede ser negativa.");
                        } else {
                            System.out.println("Error: el maximo permitido es 30 libros.");
                        }
                        rechazados++;
                        System.out.println("Dia " + dia + " - vuelva a ingresar los libros:");
                        libros = sc.nextInt();
                    }
                    validos++;
                    totalLector += libros;
                    totalGeneral += libros;
                    if (libros > mayor) {
                        mayor = libros;
                    }
                    if (libros < menor) {
                        menor = libros;
                    }
                    if (libros == 0) {
                        diasSinPrestamo++;
                        System.out.println("   -> Sin prestamo ese dia");
                    } else if (libros <= 5) {
                        bajo++;
                        System.out.println("   -> Nivel BAJO");
                    } else if (libros <= 15) {
                        medio++;
                        System.out.println("   -> Nivel MEDIO");
                    } else {
                        alto++;
                        if (libros > 25) {
                            prestamosMasivos++;
                            System.out.println("   -> Nivel ALTO (prestamo masivo)");
                        } else {
                            System.out.println("   -> Nivel ALTO");
                        }
                    }
                }
                promedioLector = (float) totalLector / DIAS;
                if (diasSinPrestamo > 10) {
                    nivelLector = "LECTOR INACTIVO";
                } else if (promedioLector >= 10) {
                    nivelLector = "LECTOR FRECUENTE";
                } else {
                    nivelLector = "LECTOR OCASIONAL";
                }
                if (totalLector > maxLector) {
                    maxLector = totalLector;
                    lectorTop = i;
                }
                System.out.println("--- Resumen del lector " + i + " ---");
                System.out.println("Libros en 20 dias: " + totalLector);
                System.out.printf("Promedio diario: %.2f%n", promedioLector);
                System.out.println("Dias sin prestamo: " + diasSinPrestamo);
                System.out.println("Tipo: " + nivelLector);
            }
            promedio = (float) totalGeneral / validos;
            if (promedio >= 15) {
                clasificacion = "BIBLIOTECA MUY ACTIVA";
            } else {
                if (promedio >= 8) {
                    clasificacion = "ACTIVIDAD MODERADA";
                } else {
                    clasificacion = "BAJA ACTIVIDAD";
                }
            }
            /*Resultados*/
            System.out.println("\n******** INFORME DE LA BIBLIOTECA ********");
            System.out.println("Total de libros prestados: " + totalGeneral);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.printf("Promedio por dia: %.2f%n", promedio);
            System.out.println("Mayor prestamo en un dia: " + mayor);
            System.out.println("Menor prestamo en un dia: " + menor);
            System.out.println("Dias nivel BAJO: " + bajo + " | MEDIO: " + medio + " | ALTO: " + alto);
            System.out.println("Prestamos masivos (mas de 25): " + prestamosMasivos);
            System.out.println("Lector con mas prestamos: " + lectorTop + " (" + maxLector + " libros)");
            System.out.println("Clasificacion final: " + clasificacion);
            System.out.println("\nRegistrar otro periodo? (s/n):");
            respuesta = sc.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S');
        System.out.println("Programa finalizado.");
        sc.close();
    }
}