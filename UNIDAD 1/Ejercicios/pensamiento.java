import java.util.Scanner;

public class pensamiento{
public static void main[String[]args]{

    Scanner sl = new Scanner;

    System.out.println("Vamos a realizar un programa para calcular el marco y el diagonal de un cuadrado con cantidades de losas impares.");

    System.out.println("Dame un valor impar de 5 a 39.999");
    double ValorCubico = sl.nextDouble();

    double Calculo = (ValorCubico - 2) * 4 + ValorCubico + (ValorCubico - 1);

    System.out.println("La cantidad de losas negra es de: "+ Calculo);

}
}