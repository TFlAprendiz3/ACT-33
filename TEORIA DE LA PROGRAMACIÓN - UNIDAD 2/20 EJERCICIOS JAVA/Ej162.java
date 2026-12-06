import java.util.Scanner;
 
public class Ej162 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int HORAS_MIN = 0, HORAS_MAX = 240;
        final int MESES = 20;
        final int JORNADA = 160;
        final float PAGO_HORA_EXTRA = 6.50f;
        /*Datos de entrada*/
        int trabajadores = 0, horas = 0, extras = 0;
        int horasTrabajador = 0, horasEmpresa = 0, extrasTrabajador = 0;
        int correctos = 0, incorrectos = 0, ausencias = 0, ausenciasTrabajador = 0;
        int maximo = 0, minimo = 0;
        int medioTiempo = 0, completo = 0, sobretiempo = 0;
        float asistencia = 0.0f, pagoExtra = 0.0f, pagoTotalExtras = 0.0f, promedio = 0.0f;
        char tipo = ' ';
        char otra = ' ';
        String evaluacion = "";
        /*Procesos y calculos*/
        do {
            horasEmpresa = 0;
            correctos = 0;
            incorrectos = 0;
            ausencias = 0;
            medioTiempo = 0;
            completo = 0;
            sobretiempo = 0;
            pagoTotalExtras = 0.0f;
            maximo = HORAS_MIN;
            minimo = HORAS_MAX;
            System.out.println("== REGISTRO DE ASISTENCIA LABORAL ==");
            System.out.println("Numero de trabajadores del departamento:");
            trabajadores = sc.nextInt();
            while (trabajadores <= 0) {
                System.out.println("Numero invalido. Digite otra vez:");
                trabajadores = sc.nextInt();
            }
            for (int t = 1; t <= trabajadores; t++) {
                horasTrabajador = 0;
                extrasTrabajador = 0;
                ausenciasTrabajador = 0;
                System.out.println("\n[Trabajador " + t + "]");
                for (int mes = 1; mes <= MESES; mes++) {
                    System.out.println("Horas trabajadas en el periodo " + mes + ":");
                    horas = sc.nextInt();
                    while (horas < HORAS_MIN || horas > HORAS_MAX) {
                        incorrectos++;
                        System.out.println("Las horas deben estar entre 0 y 240. Repita el periodo " + mes + ":");
                        horas = sc.nextInt();
                    }
                    correctos++;
                    horasTrabajador += horas;
                    extras = 0;
                    if (horas == 0) {
                        tipo = 'A';
                    } else if (horas < 80) {
                        tipo = 'M';
                    } else if (horas <= JORNADA) {
                        tipo = 'C';
                    } else {
                        tipo = 'E';
                        extras = horas - JORNADA;
                    }
                    switch (tipo) {
                        case 'A':
                            ausencias++;
                            ausenciasTrabajador++;
                            System.out.println("   -> AUSENTE");
                            break;
                        case 'M':
                            medioTiempo++;
                            System.out.println("   -> MEDIO TIEMPO");
                            break;
                        case 'C':
                            completo++;
                            System.out.println("   -> TIEMPO COMPLETO");
                            break;
                        case 'E':
                            sobretiempo++;
                            extrasTrabajador += extras;
                            System.out.println("   -> HORAS EXTRA: " + extras);
                            break;
                    }
                    if (horas > maximo) {
                        maximo = horas;
                    }
                    if (horas < minimo) {
                        minimo = horas;
                    }
                }
                horasEmpresa += horasTrabajador;
                asistencia = (float) (MESES - ausenciasTrabajador) * 100 / MESES;
                pagoExtra = extrasTrabajador * PAGO_HORA_EXTRA;
                pagoTotalExtras += pagoExtra;
                System.out.println("Horas acumuladas: " + horasTrabajador);
                System.out.printf("Asistencia: %.2f%%%n", asistencia);
                System.out.printf("Pago por %d horas extra: $%.2f%n", extrasTrabajador, pagoExtra);
                if (asistencia < 80) {
                    System.out.println("Observacion: ASISTENCIA IRREGULAR");
                } else {
                    if (extrasTrabajador > 100) {
                        System.out.println("Observacion: RIESGO DE SOBRECARGA");
                    } else {
                        System.out.println("Observacion: ASISTENCIA NORMAL");
                    }
                }
            }
            promedio = (float) horasEmpresa / correctos;
            if (ausencias > correctos / 4) {
                evaluacion = "AUSENTISMO ALTO";
            } else if (promedio > JORNADA) {
                evaluacion = "PERSONAL SOBRECARGADO";
            } else {
                evaluacion = "ASISTENCIA ADECUADA";
            }
            /*Resultados*/
            System.out.println("\n>>>>>>> INFORME DE ASISTENCIA <<<<<<<");
            System.out.println("Total de horas registradas: " + horasEmpresa);
            System.out.println("Registros correctos: " + correctos);
            System.out.println("Registros incorrectos: " + incorrectos);
            System.out.printf("Promedio de horas por periodo: %.2f%n", promedio);
            System.out.println("Maximo de horas: " + maximo);
            System.out.println("Minimo de horas: " + minimo);
            System.out.println("Ausencias: " + ausencias + " | Medio tiempo: " + medioTiempo + " | Completo: " + completo + " | Extra: " + sobretiempo);
            System.out.printf("Total pagado en horas extra: $%.2f%n", pagoTotalExtras);
            System.out.println("Clasificacion final: " + evaluacion);
            System.out.println("\nRegistrar otro departamento? (S/N):");
            otra = sc.next().charAt(0);
            otra = Character.toUpperCase(otra);
        } while (otra == 'S');
        System.out.println("Registro de asistencia terminado.");
        sc.close();
    }
}