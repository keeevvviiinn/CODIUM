import java.util.Scanner;
public class cadena2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dime una frase: ");
        String frase = sc.nextLine();

        frase = frase.replace('a','1');
        frase = frase.replace('e','2');
        frase = frase.replace('i','3');
        frase = frase.replace('o','4');
        frase = frase.replace('u','5');

        System.out.print("\n"+frase);
    }
}