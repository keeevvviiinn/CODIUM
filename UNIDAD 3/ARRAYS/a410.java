import java.util.Scanner;
import java.sql.Array;
import java.util.Arrays;
public class a410 {
    static Scanner sc = new Scanner(System.in);

    static int[] conversion(int num){

        String aux = String.valueOf(num);
        int[] x = new int[aux.length()];

        for(int i = 0; i < aux.length(); i++){
            x[i] = aux.charAt(i) - 48;
        }
        return x;
    }

    static boolean esSaltarin(int[] a){

        boolean saltarin = true;
        int z = 0;
        
        for(int i = 0; i < a.length; i++){

            if(a[z%a.length] == 0){
                saltarin = false;
            }else{
                int posicion = z;
                z = z + a[z%a.length];
                a[posicion%a.length] = 0;
            }
        }
        if(z%a.length != 0){
            saltarin = false;
        }
        return saltarin;
    }
    public static void main(String[] args) {
        
        int casos= sc.nextInt();

        for(int i = 0; i <= casos; i++){

            int num = sc.nextInt();

            int[] array = conversion(num);

            boolean resultado = esSaltarin(array);

            if(resultado){
                System.out.println("SALTARINES");
            }else{
                System.out.println("NORMALES");
            }
        }
    }
}