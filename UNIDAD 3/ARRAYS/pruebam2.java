import java.util.Arrays;
import java.util.Scanner;
public class pruebam2 {
    public static void main(String[] args) {

        int[][] m = new int[3][3];
        int contador = 0;

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                m[i][j] = (int) (Math.random()*100 + 1);
                if(Arrays.equals(m[i][j] %2 == 0)){
                    
                }
            }
            System.out.println(Arrays.toString(m[i]));
        }
    }
}