import java.util.Scanner;
public class ej828 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int ncasos = sc.nextInt();

        while (ncasos != 0) {

            int totalSegundos = 0;

            for (int i = 0; i < ncasos; i++) {

                int duracion = sc.nextInt();

                totalSegundos = totalSegundos + duracion;
            }

            int horas = totalSegundos / 3600;
            int minutos = (totalSegundos % 3600) / 60;
            int segundos = totalSegundos % 60;

            System.out.printf("%02d:%02d:%02d%n", horas, minutos, segundos);

            ncasos = sc.nextInt();
        }
    }
}