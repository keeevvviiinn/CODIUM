import java.util.Scanner;
public class ej4Ovejas {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantida de frases: ");
        int c = sc.nextInt();

        int i = 0;

        do{
            System.out.print("Dime la frase de H, M y G: ");
            String f = sc.nextLine();
            f.charAt(0);
        }while(i <= c);
    }
}