import java.util.Arrays;
public class prueba1 {
    public static void main(String[] args) {
        
        int[][] m = new int [3][3];
        int contador = 1;

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                m[i][j] = contador++;
            }
        }
        
        for(int i = 0; i < 3; i++){
            System.out.println(Arrays.toString(m[i]));
        }
    }
}