import java.util.Scanner;
public class cerillas371 {
    public static void main(String[] args) {

        Scanner sl = new Scanner(System.in);

        System.out.println("Dime un número impar de triangulos para la base de un triangulo grande: ");
        int BaseTriangulos = sl.nextInt();

        int x = 0;
        int suma = 0;

        do{
            x = x + 1;
            suma = suma + x;

        }while(x != BaseTriangulos);

        System.out.println(suma*3);
    }
}