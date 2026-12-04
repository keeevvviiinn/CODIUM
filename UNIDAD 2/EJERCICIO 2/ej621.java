import java.util.Scanner;
public class ej621 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ncasos = sc.nextInt();

        for(int i = 1; i <= ncasos; i++){
            int num = sc.nextInt();
            if(num % 2 != 0){
                System.out.println(num -1);
            } else {
                System.out.println(num + 1);
            }
        }
    }
}