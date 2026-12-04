package PENDIENTE;
import java.util.Scanner;
public class ej265 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String dato = sc.next();

        int cadena = dato.length();
        int num = Integer.valueOf(dato);

        int ceros = (int) Math.pow(10,cadena -1);
        int divisor = ceros * cadena;
        int acumulador = 0;
        int anterior = num;

        for(int i = 1; i <= cadena; i++) {
            acumulador = acumulador + anterior;
            anterior = num / divisor;
        }
        System.out.println(acumulador);
    }
}