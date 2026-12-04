
import java.util.Scanner;

public class esperafuncional {
    static Scanner sc = new Scanner(System.in);

    static String semana(){
        int max = 0;
        int dia = 0;

        for (int i = 1; i <= 7; i++) {
            int p = sc.nextInt();

            if (p > max || i == 1) {
                max = p;
                dia = i;
            }
        }

        String cadena;

        switch (dia) {
            case 1: cadena = "Lunes"; break;
            case 2: cadena = "Martes"; break;
            case 3: cadena = "Miercoles"; break;
            case 4: cadena = "Jueves"; break;
            case 5: cadena = "Viernes"; break;
            case 6: cadena = "Sábado"; break;
            case 7: cadena = "Domingo"; break;
            default: cadena = "Error"; break;
        }

        return cadena;
    }

    public static void main(String[] args) {
        int ncasos = sc.nextInt();

        for (int i = 1; i <= ncasos; i++) {
            System.out.println(semana());
        }
    }
}