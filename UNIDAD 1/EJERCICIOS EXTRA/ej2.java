import java.util.Scanner;
public class ej2 {

    public static void main(String[] args) {

        int d1 = (int) (Math.random() * 6) +1;
        int d2 = (int) (Math.random() * 6) +1;

        do{
            d1 = (int) (Math.random() * 6) +1;
            d2 = (int) (Math.random() * 6) +1;
            System.out.println("Dado 1: "+d1+" Dado 2: "+d2);
        }while(d1 != d2);

        System.out.print("FIN.");
    }
}