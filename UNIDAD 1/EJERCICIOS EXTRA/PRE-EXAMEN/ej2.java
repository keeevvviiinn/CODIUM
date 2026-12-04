import java.util.Scanner;
public class ej2 {

    public static void main(String [] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantos valientes se han subido: ");
        int ncasos = sc.nextInt();

        int p = 0;

        for(int i = 0; i <= ncasos; i++){
            System.out.print("Dime tu fehca de nacimiento en DD/MM/AAAA: ");
            String fecha = sc.next();
            System.out.print("Dime que altura tienes en cm: ");
            int altura = sc.nextInt();
            int año = Integer.valueOf(fecha.charAt(6)+fecha.charAt(7)+
                                      fecha.charAt(8)+fecha.charAt(9));
            if((2026 - año >= 16) && (altura >= 150)){
                p = p + 1;
            }                                 
        }
        System.out.print("Pueden pasar: "+ p);
    }
    
}
