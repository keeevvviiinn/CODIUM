import java.util.Scanner;
public class a369 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        String num = sc.next();

       int[] v = new int[num.length()];

       for(int i = 0; i < v.length; i++){
            v[i] = num.charAt(i);
       }

       for (int i = 0; i < v.length; i++) {
            int total = 1 * i;
            while(total != 0){
                System.out.print("1");
                total--;
            }
            System.out.println();
       }
    }
}