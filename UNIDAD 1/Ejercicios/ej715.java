import java.util.Scanner;
public class ej715{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dime la cantidad de uvas que tienes: ");
        int uvas = sc.nextInt();
        System.out.print("Dime la cantidad de personas que comeran uvas: ");
        int personas = sc.nextInt();

        int calculo = (personas * 12);

            if(uvas <= calculo){
                System.out.print("SI, tienes suficientes uvas");
    }else{
        System.out.print("NO, uvas insuficientes");
    }
}
}