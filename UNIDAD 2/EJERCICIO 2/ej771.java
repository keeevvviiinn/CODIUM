import java.util.Scanner;
public class ej771 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ncasos = sc.nextInt();

        for(int i = 1; i <= ncasos; i++){
            int num = sc.nextInt();
            System.out.println(num * 4);
        }
    }
}