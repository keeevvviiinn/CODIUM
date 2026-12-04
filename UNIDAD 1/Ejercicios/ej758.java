import java.util.Scanner;
public class ej758{
    public static void main(String[] args) {
        Scanner sl = new Scanner(System.in);

        int casos = sl.nextInt();
        int numero;
        for (int i = 0; i < casos; i++){
            numero = sl.nextInt();
            int negras = ( numero - 2) * 4 + (numero + (numero - 1));
            int blancas = ( numero * numero) - negras;
            System.out.println(negras+" "+ blancas);
        } 
    }
}