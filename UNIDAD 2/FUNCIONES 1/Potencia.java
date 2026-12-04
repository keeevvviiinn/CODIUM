import java.util.Scanner;
public class Potencia {
    public static int pow(int b, int e){
        int p = 1;
        for (int i = 0; i < e; i++){
            p = p * b;
        }
        return p;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(pow(5, 6));
    }
}