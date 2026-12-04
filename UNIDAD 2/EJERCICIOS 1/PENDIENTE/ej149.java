package PENDIENTE;
import java.util.Scanner;
public class ej149 {

    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        int max = 0;
        int casos = sc.nextInt();

        do{
            int velocidad = sc.nextInt();
            if (velocidad > max || max == 0){
                max = velocidad;
            }
            casos--;
            if (casos == 0){
                System.out.println(max);
            }
        }while(casos != 0);
    }
}