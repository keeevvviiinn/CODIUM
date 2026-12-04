import java.util.Scanner;
public class caramelos {

    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dime cuantos niños hay en la pandilla: ");
        int pandilla = sc.nextInt();

        int num = 1;
        int total = 0;
        int casos = 0;

        do{
            casos++;
            do{
                if(pandilla == 0){
                    System.out.print("No es posible calcular.");
                    return;
                }

                System.out.print("Cuantos caramelos consiguio en cada casa?");
                int caramelos = sc.nextInt();
                total = total + caramelos;
                num++;
            }while(num <= pandilla);

        int reparto = total / pandilla;
        int resto = pandilla % reparto;

            if(resto != 0){
                System.out.println("Teresa se lleva "+ reparto+ " extra.");
            }else if(resto == 0){
                System.out.println("Cada niño se lleva: " +reparto+ "caramelos.");
            }

        }while(casos <= pandilla);
    }
}