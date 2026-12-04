import java.util.Scanner;
import libreria.numeros;
public class pruebalibreriaprimos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int acumulador = 0;

        for(int i = 1; i <= 1000; i++){
            if(libreria.numeros.esPrimo(i) == true) {
                acumulador++;
            }
        }
        System.out.println(acumulador);
    }
}
