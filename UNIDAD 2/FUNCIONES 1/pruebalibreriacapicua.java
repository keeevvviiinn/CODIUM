import java.util.Scanner;
import libreria.numeros;
public class pruebalibreriacapicua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int acumulador = 0;
        for(int i = 1000; i <= 9999; i++){
            if(libreria.numeros.esCapicua(i) == true) {
                acumulador++;
            }
        }
        System.out.println(acumulador);
    }
}