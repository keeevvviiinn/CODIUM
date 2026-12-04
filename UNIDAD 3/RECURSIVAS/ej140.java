import java.util.Scanner;
public class ej140 {
    static Scanner sc = new Scanner(System.in);

    static int suma(int a){

        String longitud = String.valueOf(a);
        int total = 0;

        for(int i = longitud.length() -1; i >= 0; i--){
            int primero = longitud.charAt(i) -48;
            total = total + primero;
            if(i != 0){
                System.out.print(primero+" + ");
            }else{
                System.out.print(primero +" = ");
            }
            
        }
        return total;
    }

    public static void main(String[] args) {
        
        int a = sc.nextInt();

        while(a >= 0){

           System.out.println(suma(a));
           a = sc.nextInt();
        }
    }
}