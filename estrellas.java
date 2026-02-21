import java.util.Scanner;
public class estrellas {

    public static void main(String[]args){

        Scanner teclado = new Scanner(System.in);
        System.out.print("ingresa la cantidada de niveles:");
        int niveles = teclado.nextInt();

        for (int i = 1; i <=niveles; i++){

        for (int j = 1 ; j <= i; j++){
            System.out.print("*");
        }
        System.out.println();

        }


    }
}

