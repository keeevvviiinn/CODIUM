package EXTRA;
import java.util.Scanner;
public class trazo {
    public static void main(String [] args) {

        int num = 0;
        do{
            System.out.print(num);
        }while (num <= 100);

        for(int i=0; i <= 10; i++){
            System.out.println(num);
            num += 10;
        }
    }
}