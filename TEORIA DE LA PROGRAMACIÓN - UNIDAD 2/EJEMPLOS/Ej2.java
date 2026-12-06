import java.util.Scanner;

public class Ej2 {
    /*Inicio
    clave = casa
    clave_i = ""
    para i hasta 3 hacrer
    
       leer clave_i
       si clave == clave_i
         
         presnetar "Acceso concedido"
         saltar
         cont++
    fin para
    si cont == 3
        presentar "Acceso denegado"
    */
   public static void main (String[] args){ 
       Scanner sc = new Scanner(System.in);
       String clave = "ALBC";
       String clave_i = "";
       int intentos = 3;
       int cont = 0;

       for (int i = 0; i < intentos; i++){
        System.out.println("Ingrese la contraseña");
        clave_i = sc.next();
        
       }


   }

}