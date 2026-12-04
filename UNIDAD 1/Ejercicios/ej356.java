import java.util.Scanner;

public class ej356 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dime el primer número: ");
        long uno = sc.nextLong();

        System.out.print("Dime el segundo número: ");
        long dos = sc.nextLong();

        System.out.print("Dime el tercer número: ");
        long tres = sc.nextLong();

        if (uno > dos && dos > tres) {
            System.out.println(uno + " " + dos + " " + tres);
        }if (uno > tres && tres > dos) {
            System.out.println(uno + " " + tres + " " + dos);
        }if (dos > uno && uno > tres) {
            System.out.println(dos + " " + uno + " " + tres);
        }if (dos > tres && tres > uno) {
            System.out.println(dos + " " + tres + " " + uno);
        }if (tres > uno && uno > dos) {
            System.out.println(tres + " " + uno + " " + dos);
        }if (tres > dos && dos > uno) {
            System.out.println(tres + " " + dos + " " + uno);
        }
    }
}