import java.util.Scanner;
public class ej1 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[]a = new int[10];

        for(int i = 0; i < a.length; i++){
            a[i] = i + 1;
            System.out.printf("Posicion "+(i+1)+": "+(a[i])+"%n");
        }
        for(int x = a.length -1; x >= 0; x--){
            a[x] = x;
            System.out.printf("Posicion "+(x+1)+": "+(a[x])+"%n");
        }
    }
}