import java.util.Arrays;
import java.util.Scanner;
public class ej2 {

    public static void main(String[] args) {

        int[] v1 = new int[10];
        int[] v2 = new int[10];
        int[] v3 = new int[5];

        for(int i = 0; i < v1.length; i++){
            v1[i] = i + 1;
            v2[i] = (i + 1)* 2;
            System.out.println("v1: "+ v1[i]);
            System.out.println(" v2: " + v2[i]);
        }

        if(!Arrays.equals(v1, v2)){
            System.out.println(Arrays.toString(v1));
            System.out.println(Arrays.toString(v2));
        }

        int posicion = 0;

        for(int x = 0; x < v1.length; x++){
            v1[x] = x + 1;
            v2[x] = (x + 1)* 2;

            if(Arrays.binarySearch(v1, x) == 7){
                posicion = x-1;
            }
        }

        if(posicion != 0){
                System.out.println("posicion: "+ posicion);
            }else{
                System.out.println(Arrays.toString(v1));
            }
    }
}
