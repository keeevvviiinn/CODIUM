import java.util.Scanner;
public class nochevieja {

    static Scanner sc = new Scanner(System.in);

    static int minutos(String hora){

        String horas = hora.substring(0,2);
        String minutos = hora.substring(3,5);

        int horas1 = Integer.valueOf(horas);
        int minutos1 = Integer.valueOf(minutos);

        int res1 = 23 - horas1;
        int res2 = 60 - minutos1;

        int min = res1 * 60;
        min = min + res2;

        return min;
    }

    public static void main(String[] args) {
        
        String hora = sc.next();

        while(! hora.equals("00:00")){
            if(! hora.equals("00:00")){
            System.out.println(minutos(hora));
            }

            hora = sc.next();
        }
    }
}