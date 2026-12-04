import java.util.Scanner;
public class anunciocaro {
    static Scanner sc = new Scanner(System.in);

    static void restante(String hora){

        String horas = hora.substring(0,2);
        String minutos = hora.substring(3,5);
        String segundos = hora.substring(6,8);

        int horas1 = Integer.valueOf(horas);
        int minutos1 = Integer.valueOf(minutos);
        int segundos1 = Integer.valueOf(segundos);

        int resh = 23 - horas1;
        int resm = 59 - minutos1;
        int ress = 60 - segundos1;

        System.out.printf("%02d:%02d:%02d%n", resh, resm, ress);

    }

    public static void main(String[] args) {

        int ncasos = sc.nextInt();

        for(int i = 1; i <= ncasos; i++ ){

            String hora = sc.next();

            restante(hora);
        }
    }
}