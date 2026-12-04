import java.util.Scanner;
public class contar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Dime un año: ");
        int año = sc.nextInt();

        if(año > 0){
            System.out.print("El año que seria si existiera un año 0 seria de: "+ (año - 1));

        }else if(año <= 0){
            System.out.print("El año que seria si existiera un año 0 es: "+ año);

        }
    }
}