import java.util.Scanner;
public class escalones{
    public static void main(String[]args){

        Scanner sl = new Scanner(System.in);

        System.out.print("Dime la cantida de escalones que se debe subir con un máximo de 1.000.000: ");
        double escalones = sl.nextDouble();

        System.out.print("\nDime la cantidad de escalones que puede subir a la vez: \n");
        int subir = sl.nextInt();

        double subidas = escalones / subir;
        double restantes = escalones % subir;

        System.out.printf("\nLa cantidad de pasos que ha necesitado hacer es de: "+ (int)Math.ceil(subidas + restantes));
    }
}