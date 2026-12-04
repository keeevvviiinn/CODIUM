import java.util.Scanner;
public class ej2 {

    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dime un numero base: ");
        int base = sc.nextInt();

        System.out.print("Dime un numero exponente: ");
        int expo = sc.nextInt();

        int cal1 = base % 5;

        if(cal1 == 0){
            System.out.print("Tu número base es entero.");
        }
    }
    
}
