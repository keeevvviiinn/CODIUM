import java.util.Scanner;

public class decenas {

    public static void main(String [] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Dime un numero de 1 al 100: ");
        String num = sc.next();

        int num1 = num.charAt(0) - 48;
        int num2 = num.charAt(1) - 48;

        int calculo = (num1 * 10);
        int calculo2 = (calculo + 10);

        if (num.length() < 3 && num2 <= 4) {

            System.out.print("La decena mas cercana es: " + calculo);

        } else if (num.length() < 3 && num2 <= 9) {

            System.out.print("La decena mas cercana es: " + calculo2);

        } else if (num.length() == 3) {

            int num3 = num.charAt(2) - 48;

            int calculo_1 = (num1 * 100);
            int calculo_2 = (num1 * 10);
            int calculo_3 = (calculo_1 + calculo_2);

            System.out.print("La decena mas cercana es: "+ calculo_3);
        }
    }
}