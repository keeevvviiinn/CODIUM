import java.util.Scanner;
public class ParImpar {
    public static int par(int num){
        if(num % 2 == 0){
            return 0;
        }else {
            return 1;
        }
    }

    public static void presentar(String nombre){
        System.out.println("Hola, soy "+nombre);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int x = par(num);

        if(x == 0){
            System.out.println("Es par");
        }
        if(x == 1) {
            System.out.println("Es Impar");
        }

        presentar("Kevin");
    }
}