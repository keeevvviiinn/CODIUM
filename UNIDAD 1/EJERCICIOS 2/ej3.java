import java.util.Scanner;
public class ej3 {

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Dime tu número: ");
        int cambio = sc.nextInt();
        int resultado = 0;

        if( cambio <0){
            String num = String.valueOf(cambio);
            resultado = num.length();
            System.out.print("La cantidad de digitos es: ")+ (resultado - 1);
        }else if(cambio >=0){
            String num = String.valueOf(cambio);
            resultado = num.length();
            System.out.print("La cantidad de digitos es: "+ resultado);
        }
    }
    
}
