package EXTRA;
import java.util.Scanner;

public class incremento2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 4; i++){

            for(int j = 1; j <= 6; j++){
                System.out.print(i +"-"+ j+ " ");
            }
            System.out.println();
        }
    }
}