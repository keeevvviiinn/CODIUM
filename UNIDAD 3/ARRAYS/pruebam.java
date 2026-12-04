import java.util.Arrays;
public class pruebam {
    public static void main(String[] args) {
        
        String[][] m = new String[4][5];

        for(int i = 0; i < 4;i++){
            for(int j = 0; j < 5;j++){

                char c = (char) ((Math.random()*26) +65);

                m[i][j] = "" + c;
            }
            System.out.println(Arrays.toString(m[i]));
        }
    }
}