import java.util.Scanner;
public class ej842 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ncasos = sc.nextInt();

        for(int i = 1; i <= ncasos; i++){
            int value3 = sc.nextInt();
            int value2 = sc.nextInt();
            int value1 = sc.nextInt();
            
            System.out.println((value3 * 3) + (value2 * 2) + (value1));
        }
    }
    
}
