import java.util.Scanner;
public class parchis407{
    public static void main(String[]args){

        Scanner sl = new Scanner(System.in);

        System.out.print("Dime cuantas cantidad de casillas quiere que haya: ");
        int casillas = sl.nextInt();

        System.out.print("\nDime en que casilla estas: ");
        int estado_casillas = sl.nextInt();

        System.out.print("\nDime que número has sacado en el dado con máximo de casillas: ");
        int dado = sl.nextInt();

        int resultado = (dado + estado_casillas);
        if (resultado > casillas) {
            resultado = casillas - ( resultado - casillas );
        }
        System.out.println("\nTe has quedado en la casilla: " + resultado);
    }
}