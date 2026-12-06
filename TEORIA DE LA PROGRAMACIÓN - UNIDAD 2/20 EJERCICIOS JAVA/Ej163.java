import java.util.Scanner;
 
public class Ej163 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final float IMPORTE_MIN = 1.0f, IMPORTE_MAX = 10000.0f;
        final int LINEAS = 20;
        final float IVA = 0.15f;
        /*Datos de entrada*/
        int facturas = 0;
        int aceptados = 0, rechazados = 0;
        int menores = 0, medianas = 0, mayores = 0, conDescuento = 0;
        float importe = 0.0f, descuento = 0.0f, baseImponible = 0.0f, impuesto = 0.0f;
        float subtotalFactura = 0.0f, ivaFactura = 0.0f, totalFactura = 0.0f;
        float ventasNetas = 0.0f, ivaRecaudado = 0.0f, totalCobrado = 0.0f;
        float importeMayor = 0.0f, importeMenor = 0.0f, ticketPromedio = 0.0f;
        String categoria = "", tipoNegocio = "", respuesta = "";
        /*Procesos y calculos*/
        do {
            aceptados = 0;
            rechazados = 0;
            menores = 0;
            medianas = 0;
            mayores = 0;
            conDescuento = 0;
            ventasNetas = 0.0f;
            ivaRecaudado = 0.0f;
            totalCobrado = 0.0f;
            importeMayor = IMPORTE_MIN;
            importeMenor = IMPORTE_MAX;
            System.out.println("~~~~~~ SISTEMA DE FACTURACION ~~~~~~");
            System.out.println("Cantidad de facturas a emitir:");
            facturas = sc.nextInt();
            while (facturas <= 0) {
                System.out.println("Debe emitir al menos una factura:");
                facturas = sc.nextInt();
            }
            for (int f = 1; f <= facturas; f++) {
                subtotalFactura = 0.0f;
                ivaFactura = 0.0f;
                System.out.println("\nFACTURA 001-00" + f);
                for (int linea = 1; linea <= LINEAS; linea++) {
                    System.out.println("Importe de la linea " + linea + " en dolares:");
                    importe = sc.nextFloat();
                    while (importe < IMPORTE_MIN || importe > IMPORTE_MAX) {
                        rechazados++;
                        System.out.println("Importe no permitido ($1 - $10000). Digite de nuevo:");
                        importe = sc.nextFloat();
                    }
                    aceptados++;
                    descuento = 0.0f;
                    if (importe > 5000) {
                        categoria = "MAYOR";
                        descuento = importe * 0.10f;
                        mayores++;
                    } else if (importe > 1000) {
                        categoria = "MEDIANA";
                        descuento = importe * 0.05f;
                        medianas++;
                    } else {
                        categoria = "MENOR";
                        menores++;
                    }
                    if (descuento > 0) {
                        conDescuento++;
                    }
                    baseImponible = importe - descuento;
                    impuesto = baseImponible * IVA;
                    subtotalFactura += baseImponible;
                    ivaFactura += impuesto;
                    if (importe > importeMayor) {
                        importeMayor = importe;
                    }
                    if (importe < importeMenor) {
                        importeMenor = importe;
                    }
                    System.out.printf("   %s | desc: $%.2f | IVA: $%.2f%n", categoria, descuento, impuesto);
                }
                totalFactura = subtotalFactura + ivaFactura;
                ventasNetas += subtotalFactura;
                ivaRecaudado += ivaFactura;
                totalCobrado += totalFactura;
                System.out.printf("Subtotal: $%.2f%n", subtotalFactura);
                System.out.printf("IVA 15%%: $%.2f%n", ivaFactura);
                System.out.printf("TOTAL A PAGAR: $%.2f%n", totalFactura);
                if (totalFactura > 20000) {
                    System.out.println("Factura de alto valor: requiere autorizacion");
                }
            }
            ticketPromedio = ventasNetas / aceptados;
            if (mayores >= 3) {
                tipoNegocio = "VENTAS MAYORISTAS";
            } else {
                if (ticketPromedio > 1000) {
                    tipoNegocio = "VENTAS MIXTAS";
                } else {
                    tipoNegocio = "VENTAS MINORISTAS";
                }
            }
            /*Resultados*/
            System.out.println("\n=========== RESUMEN DE FACTURACION ===========");
            System.out.printf("Ventas netas: $%.2f%n", ventasNetas);
            System.out.printf("IVA recaudado: $%.2f%n", ivaRecaudado);
            System.out.printf("Total cobrado: $%.2f%n", totalCobrado);
            System.out.println("Lineas aceptadas: " + aceptados);
            System.out.println("Lineas rechazadas: " + rechazados);
            System.out.printf("Valor promedio por linea: $%.2f%n", ticketPromedio);
            System.out.printf("Importe mayor: $%.2f  Importe menor: $%.2f%n", importeMayor, importeMenor);
            System.out.println("MENOR: " + menores + "  MEDIANA: " + medianas + "  MAYOR: " + mayores);
            System.out.println("Lineas con descuento: " + conDescuento);
            System.out.println("Clasificacion final: " + tipoNegocio);
            System.out.println("\nProcesar otro lote de facturas? (s/n):");
            respuesta = sc.next();
            respuesta = respuesta.toLowerCase();
        } while (respuesta.equals("s"));
        System.out.println("Facturacion finalizada.");
        sc.close();
    }
}