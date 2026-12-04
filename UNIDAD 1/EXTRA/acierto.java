package EXTRA;
import java.util.Scanner;
public class acierto {

    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Acierta un número del 1 al 10");

        int numero = (int) (Math.random()*10 + 1);

        boolean acierto = false;

        do{
            System.out.print("Dime un número: ");
            int n = sc.nextInt();
            if (n == numero){

                acierto = true;
                System.out.println("Has acertado fenomeno :)");
            }
        }while(!acierto);

    }
    
}