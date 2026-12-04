import libreria.numeros;
import java.util.Scanner;
public class pruebalibreriaej100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long num = sc.nextLong();
        long num1 = 0;
        do{
            num1 = num;
            long vuelta = libreria.numeros.volteaNum(num);
            num = vuelta - num1;
        }while(num != 6174);
    }
}