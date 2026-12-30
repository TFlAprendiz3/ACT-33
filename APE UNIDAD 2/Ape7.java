import java.util.Scanner; 
 
public class Servicios { 
   public static void main(String[] args) { 
 
      /* Constantes del ejercicio */ 
 
      final float Precio_B = 7.99f, Precio_E = 11.99f, Precio_P = 15.99f;       final float Costo_perf_extra = 2.0f; 
      final int perf_includ = 2; 
 
      /* Datos de entrada */ 
 
      int num_serv = 0, cant_perf = 0;       char plan_serv, calidad; 
      float precio_base = 0.0f, total_perf_extra = 0.0f, mensualidad = 0.0f, costo_total = 0.0f; 
 
      Scanner sc = new Scanner(System.in); 
 
      /* Lectura de datos ingresados */ 
 
      System.out.println("Ingrese el numero de servicios:");       num_serv = sc.nextInt(); 
      System.out.println("Ingrese plan ('B' basico, 'E' estandar, 'P' premium):");       plan_serv = sc.next().charAt(0); 
      System.out.println("Ingrese la cantidad de perfiles:");       cant_perf = sc.nextInt(); 
      System.out.println("Ingrese la calidad que desee ('S' sd, 'H' hd, '4' 4K):");       calidad = sc.next().charAt(0); 
 
      /* Evaluar condicion */ 
 
      if (plan_serv == 'B' || plan_serv == 'b') { 
         precio_base = Precio_B; 
      } else if (plan_serv == 'E' || plan_serv == 'e') { 
         precio_base = Precio_E; 
      } else if (plan_serv == 'P' || plan_serv == 'p') { 
         precio_base = Precio_P; 
      } else { 
         System.out.println("EL PLAN INGRESADO NO ES VALIDO."); 
      } 
 
      if (cant_perf > perf_includ) { 
         total_perf_extra = (cant_perf - perf_includ) * Costo_perf_extra; 
      } else { 
         total_perf_extra = 0.0f; 
      } 
 
      /* Procesos y calculos */ 
 
      mensualidad = (precio_base + total_perf_extra) * num_serv;       costo_total = mensualidad * 0.95f; 
 
      /* Resultados */ 
 
      System.out.println("El plan seleccionado fue: " + plan_serv); 
      System.out.println("La calidad elegida fue: " + calidad); 
      System.out.printf("El costo mensual es: %.2f%n", mensualidad); 
      System.out.printf("Con el descuento de 5%%, el costo es: %.2f%n", costo_total); 
 
      sc.close(); 
   } } 
