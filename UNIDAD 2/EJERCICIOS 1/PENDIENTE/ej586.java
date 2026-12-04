package PENDIENTE;
import java.util.Scanner;
public class ej586 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ncasos = sc.nextInt();

        while(ncasos != 0){
            int calendarios = sc.nextInt();
            int max = 0;
            int min = 0;
            for(int i = 1; i <= calendarios; i++){
                int actual = sc.nextInt();
                if(actual < min || i == 1){
                    min = actual;
                }
                if(actual > max || i == 1){
                    max = actual;
                }
            }
            System.out.println((max - min) - 2 + 1);
            ncasos--;
        }
    }
}