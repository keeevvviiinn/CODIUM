import java.util.Scanner;
public class ej743 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int docus = sc.nextInt();

        while(docus != 0){
            int pagtot = 0;
            for(int i = 1; i <= docus; i++){
                int pags = sc.nextInt();
                int cal = pags / 2;
                pagtot = pagtot + cal;
            }
            System.out.println(pagtot);
            docus = sc.nextInt();
        }
    } 
}