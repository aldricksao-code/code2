import java.util.Scanner;
public class menucomida {

    public static void main(String[] args) {
       Scanner teclado = new Scanner(System.in);
       int opcion;
       
       do{
        System.out.println("===menu de comida===");
        System.out.println("1. hamburguesa");
        System.out.println("2. pizza");
        System.out.println("3. pollo");
        System.out.println("4. arroz frito");
        System.out.println("5. dulce de leche");
        System.out.println("6. salir");
        System.out.print("selecciona una opcion: ");

        opcion = teclado.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Has seleccionado hamburguesa");
                break;
            case 2:
                System.out.println("Has seleccionado pizza");
                break;
            case 3:
                System.out.println("Has seleccionado pollo");
                break;
            case 4:
                System.out.println("Has seleccionado arroz frito");
                break;
            case 5:
                System.out.println("Has seleccionado dulce de leche");
                break;
            case 6:
                System.out.println("gracias por usar el menu.");
                break;

                default:
                    System.out.println("Opción no válida");
        }

        }while(opcion !=6);



       }
}
