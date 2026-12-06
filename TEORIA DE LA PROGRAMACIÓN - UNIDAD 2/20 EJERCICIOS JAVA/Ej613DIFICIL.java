import java.util.Scanner;
 
public class Ej613DIFICIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final float IMPORTE_MIN = 1.0f, IMPORTE_MAX = 10000.0f;
        final int OPERACIONES = 20;
        final float IVA = 0.15f, RETENCION = 0.02f;
        /*Datos de entrada*/
        int menu = 0, sucursales = 0;
        int aceptadas = 0, rechazadas = 0, revisiones = 0, retenidas = 0;
        int pequenas = 0, medianas = 0, grandes = 0, corporativas = 0;
        int sucursalLider = 0, sucursalBaja = 0;
        float importe = 0.0f, descuento = 0.0f, neto = 0.0f, iva = 0.0f, retencion = 0.0f;
        float ventasSucursal = 0.0f, ivaSucursal = 0.0f, retSucursal = 0.0f;
        float ventasTotales = 0.0f, ivaTotal = 0.0f, retTotal = 0.0f;
        float mayorOperacion = 0.0f, menorOperacion = 0.0f, mayorSucursal = 0.0f, menorSucursal = 0.0f;
        float promedioSucursal = 0.0f, promedioGeneral = 0.0f;
        String tipo = "", perfil = "";
        boolean registrado = false;
        /*Procesos y calculos*/
        do {
            System.out.println("\n$$$$$ FACTURACION MULTISUCURSAL $$$$$");
            System.out.println("1. Registrar operaciones");
            System.out.println("2. Resumen de ventas");
            System.out.println("3. Resumen de impuestos");
            System.out.println("4. Salir");
            System.out.println("Opcion del menu:");
            menu = sc.nextInt();
            switch (menu) {
                case 1:
                    aceptadas = 0;
                    rechazadas = 0;
                    revisiones = 0;
                    retenidas = 0;
                    pequenas = 0;
                    medianas = 0;
                    grandes = 0;
                    corporativas = 0;
                    ventasTotales = 0.0f;
                    ivaTotal = 0.0f;
                    retTotal = 0.0f;
                    mayorOperacion = IMPORTE_MIN;
                    menorOperacion = IMPORTE_MAX;
                    mayorSucursal = -1.0f;
                    menorSucursal = IMPORTE_MAX * OPERACIONES + 1;
                    System.out.println("Numero de sucursales:");
                    sucursales = sc.nextInt();
                    while (sucursales <= 0) {
                        System.out.println("Ingrese al menos una sucursal:");
                        sucursales = sc.nextInt();
                    }
                    for (int s = 1; s <= sucursales; s++) {
                        ventasSucursal = 0.0f;
                        ivaSucursal = 0.0f;
                        retSucursal = 0.0f;
                        System.out.println("\n### SUCURSAL " + s + " ###");
                        for (int o = 1; o <= OPERACIONES; o++) {
                            System.out.println("Sucursal " + s + " - importe de la operacion " + o + ":");
                            importe = sc.nextFloat();
                            while (importe < IMPORTE_MIN || importe > IMPORTE_MAX) {
                                rechazadas++;
                                System.out.println("Importe no admitido ($1 a $10000). Reingrese sin perder lo anterior:");
                                importe = sc.nextFloat();
                            }
                            aceptadas++;
                            descuento = 0.0f;
                            retencion = 0.0f;
                            if (importe < 500) {
                                tipo = "PEQUENA";
                                pequenas++;
                            } else if (importe < 2000) {
                                tipo = "MEDIANA";
                                medianas++;
                                descuento = importe * 0.03f;
                            } else if (importe < 8000) {
                                tipo = "GRANDE";
                                grandes++;
                                descuento = importe * 0.06f;
                            } else {
                                tipo = "CORPORATIVA";
                                corporativas++;
                                descuento = importe * 0.08f;
                            }
                            neto = importe - descuento;
                            iva = neto * IVA;
                            if (neto > 1000) {
                                retencion = neto * RETENCION;
                                retenidas++;
                            }
                            if (importe >= 9000) {
                                revisiones++;
                                System.out.println("   Operacion marcada para revision");
                            }
                            ventasSucursal += neto;
                            ivaSucursal += iva;
                            retSucursal += retencion;
                            if (importe > mayorOperacion) {
                                mayorOperacion = importe;
                            }
                            if (importe < menorOperacion) {
                                menorOperacion = importe;
                            }
                            System.out.printf("   %s: neto $%.2f, IVA $%.2f, retencion $%.2f%n", tipo, neto, iva, retencion);
                        }
                        ventasTotales += ventasSucursal;
                        ivaTotal += ivaSucursal;
                        retTotal += retSucursal;
                        promedioSucursal = ventasSucursal / OPERACIONES;
                        if (ventasSucursal > mayorSucursal) {
                            mayorSucursal = ventasSucursal;
                            sucursalLider = s;
                        }
                        if (ventasSucursal < menorSucursal) {
                            menorSucursal = ventasSucursal;
                            sucursalBaja = s;
                        }
                        System.out.printf("Parcial sucursal %d: ventas $%.2f | IVA $%.2f | retenciones $%.2f%n", s, ventasSucursal, ivaSucursal, retSucursal);
                        System.out.printf("Promedio por operacion: $%.2f%n", promedioSucursal);
                    }
                    promedioGeneral = ventasTotales / aceptadas;
                    if (corporativas + grandes >= aceptadas / 2) {
                        perfil = "CARTERA DE CLIENTES GRANDES";
                    } else {
                        if (revisiones > 0) {
                            perfil = "CARTERA MIXTA CON REVISIONES";
                        } else {
                            perfil = "CARTERA MINORISTA";
                        }
                    }
                    registrado = true;
                    break;
                case 2:
                    if (registrado) {
                        /*Resultados*/
                        System.out.println("\n======== RESUMEN DE VENTAS ========");
                        System.out.println("Operaciones aceptadas: " + aceptadas + "  Rechazadas: " + rechazadas);
                        System.out.printf("Ventas netas totales: $%.2f%n", ventasTotales);
                        System.out.printf("Promedio por operacion: $%.2f%n", promedioGeneral);
                        System.out.printf("Operacion mayor: $%.2f  menor: $%.2f%n", mayorOperacion, menorOperacion);
                        System.out.println("PEQUENA " + pequenas + " | MEDIANA " + medianas + " | GRANDE " + grandes + " | CORPORATIVA " + corporativas);
                        System.out.printf("Sucursal lider: %d ($%.2f)  Sucursal mas baja: %d ($%.2f)%n", sucursalLider, mayorSucursal, sucursalBaja, menorSucursal);
                        System.out.printf("Diferencia entre sucursales: $%.2f%n", mayorSucursal - menorSucursal);
                        System.out.println("Operaciones en revision: " + revisiones);
                        System.out.println("Clasificacion final: " + perfil);
                    } else {
                        System.out.println("No hay operaciones registradas.");
                    }
                    break;
                case 3:
                    if (registrado) {
                        System.out.println("\n------ RESUMEN DE IMPUESTOS ------");
                        System.out.printf("IVA 15%% generado: $%.2f%n", ivaTotal);
                        System.out.printf("Retenciones 2%%: $%.2f en %d operaciones%n", retTotal, retenidas);
                        System.out.printf("Total a cobrar con IVA: $%.2f%n", ventasTotales + ivaTotal);
                    } else {
                        System.out.println("No hay operaciones registradas.");
                    }
                    break;
                case 4:
                    System.out.println("Fin de la facturacion.");
                    break;
                default:
                    System.out.println("Opcion no disponible.");
            }
        } while (menu != 4);
        sc.close();
    }
}