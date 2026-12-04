import java.util.Scanner;
public class ej1 {

    public static void main(String[] args) {

        int d1 = (int) (Math.random() * 6) +1;
        int d2 = (int) (Math.random() * 6) +1;
        int d3 = (int) (Math.random() * 6) +1;

        int total = (d1 + d2 + d3);

        System.out.println("dado 1: "+ d1+ " dado 2: "+ d2+ " dado 3:"+ d3+".");
        System.out.printf("El total fue de: %d + %d + %d = %d", d1,d2,d3,total);
    }
}