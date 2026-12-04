import java.util.Scanner;
public class mayor{

    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);
        int edad = 0;

        System.out.println("Introduce una edad");
        edad = sc.nextInt();

        if(edad >=18){

            System.out.println("Eres mayor de edad");
        }
        if(edad <18){

            System.out.println("Eres menor de edad\n");
        }
        
        System.out.println("¡FIN DEL PROGRAMA!");


    }
}