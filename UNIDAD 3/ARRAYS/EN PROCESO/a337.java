import java.util.Arrays;
import java.util.Scanner;
public class a337{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int ncasos = sc.nextInt();
        int[] arriba = new int[6];
        int[] abajo = new int[6];
        boolean acumulador = true;
        int total = 0;
        int total2 = 0;

        for(int i = 0; i < ncasos; i++){
            for(int j = 0; j < arriba.length; j++){
                arriba[j] = sc.nextInt();
            }
            for(int j = 0; j < abajo.length; j++){
                abajo[j] = sc.nextInt();
            }
            for(int j = 0; j < 6; j++){
                total = arriba[0] + abajo[0];
                total2 = arriba[j] + abajo[j];
                if(total2 != total){
                    acumulador = false;
                }
            }

            if(acumulador){
                System.out.println("SI");
            }else{
                System.out.println("NO");
            }
        }
    }
}