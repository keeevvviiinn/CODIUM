package HALLOWEN;
import java.util.Scanner;

public class historia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa fecha; DD/MM: ");
        String fecha = sc.next();

        int dia = Integer.valueOf(""+ fecha.charAt(0) + fecha.charAt(1));
        String mes = (""+ fecha.charAt(4) + fecha.charAt(4));

        int respuesta = 0;

        if (mes.equals("09")){
            System.out.print(respuesta = (31 + 30 - dia));
        }else{
            System.out.print(respuesta = (31 - dia));
        }

        System.out.print(+ respuesta);

    }
    
}
