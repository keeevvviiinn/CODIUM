package EXTRA;
import java.util.Scanner;
public class interruptor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean menor = false;

        do{

            System.out.print("Introduce edad: ");
            int edad = sc.nextInt();
            if(edad < 18){

                menor = true;
                System.out.println("Ya hay una persona menor de edad.");
            }

        }while ( ! menor);
    }
}