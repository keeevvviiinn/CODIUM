import java.util.Scanner;

public class higos{
    public static void main(String[]args){

    Scanner sl = new Scanner(System.in);

    System.out.print("Dime la cantidad de personas que hay en la pandilla: ");
    int pandilla = sl.nextInt();

    System.out.print("Dime la cantidad de higos que recoge la pandilla: ");
    int higos = sl.nextInt();

    int calculo = higos / Pandilla;
    int residuo = higos % Pandilla;

    System.out.print("La cantidad de higos que se lleva Manola es de: "+ (calculo + residuo));
    
}
}