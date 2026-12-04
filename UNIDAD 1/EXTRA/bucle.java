package EXTRA;
import java.util.Scanner;

public class bucle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;

        do {
            System.out.print("\nDime un número: ");
            num = sc.nextInt();
            System.out.print("El número es "+ num);

        } while (num <= 0);

        System.out.print("\nFIN, HAS GANADO!");
    }
}