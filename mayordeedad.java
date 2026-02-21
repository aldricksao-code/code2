import java.util.Scanner;
 public class mayordeedad {
    public static void main (String[]args) {
    
    
    Scanner entrada = new Scanner (System.in);

    System.out.print("ingresa tu edad");
    int edad = entrada.nextInt();

    if (edad >= 18) {
    System.out.println ("eres mayor de edad");
    } else {
      System.out.println("eres menor de edad");

       }

       entrada.close();
       

   }
 }
