import java.util.Scanner;

public class CalculadoraVariablesE1{
    public static void main(String[]args){
        
        
        Scanner Lectura = new Scanner(System.in);
        
        System.out.print("Introduce el valor(númerico) de x: ");
        
        double ValorX = Lectura.nextDouble();
        
        System.out.print("Introduzca el valor(númerico) de y: ");
        
        double ValorY = Lectura.nextDouble();
        
        System.out.println("¿Usted que operación básica quiere realizar?\nsuma\nresta\ndivision\nmultiplicación\n");
        
        String Operación = Lectura.next();
        
        double suma;
        double resta;
        double division;
        double multiplicación;
        
        suma = ValorX + ValorY;
        resta = ValorX - ValorY;
        division = ValorX / ValorY; 
        multiplicación = ValorX * ValorY;
        
        
        System.out.println("\nUsted eligió la operación: "+ Operación);
        
        System.out.println("\nY sus resultados son:");
        
        System.out.printf("\nLa suma es: %.2f%n",+ suma);
        System.out.printf("\nLa resta es: %.2f%n",+ resta);
        System.out.printf("\nLa división es: %.3f%n",+ division);
        System.out.printf("\nLa multiplicación es: %.2f%n",+ multiplicación);
    }
}