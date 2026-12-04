import java.util.Scanner;
public class transportando {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Dime el peso máxim de la bolsa: ");
        int max = sc.nextInt();

        System.out.print("Dime cuantas calabazas hay: ");
        int calabazas = sc.nextInt();

        int num = 1;
        double total = 0;

        do{
            System.out.print("Que peso tiene la calabaza: ");
            double peso = sc.nextDouble();
            total = total + peso;
            num++;
        }while(num <= calabazas);

        if(total <= max){
            System.out.print("SI.");
        }else{
            System.out.print("NO.");
        }

    }

}