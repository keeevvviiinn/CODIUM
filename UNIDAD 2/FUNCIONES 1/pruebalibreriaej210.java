import java.util.Scanner;
import libreria.numeros;
public class pruebalibreriaej210 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ncasos = sc.nextInt();
    
        for(int i = 1; i <= ncasos; i++){
            String letra = sc.next();
            int num = 0;
            int total = 0;
            for(int j = 0; j < letra.length(); j++){
                int num1 = letra.charAt(j);
                num = num + num1;
            }
            System.out.println(num - 2);
        }
    }
}