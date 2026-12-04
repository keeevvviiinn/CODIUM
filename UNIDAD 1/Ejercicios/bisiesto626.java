import java.util.Scanner;
public class bisiesto626 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dime una fecha estilo DD/MM/AAAA y te diré el proximo dia bisiesto: ");
        String fecha = sc.nextLine();

        int dia = Integer.parseInt(fecha.substring(0, 2));
        int mes = Integer.parseInt(fecha.substring(3, 5));
        int año = Integer.parseInt(fecha.substring(6, 10));

        int resto = (año % 4);
        
        if(resto > 0){
            System.out.print("Tu año no es bisiesto");
        }else if(resto == 0){
            System.out.print("Tu año es bisiesto");
        }if(mes <= 02 && dia <=28){
            System.out.print("El próximo año bisiesto es: "+ año);
        }
    }
}