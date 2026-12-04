import java.util.Scanner;
public class ej191 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ncasos = sc.nextInt();

        for(int i = 1; i <= ncasos; i++){
            int anterior = 0;
            int acumulado = 0;
            int compartimentos = sc.nextInt();
            int litrosm = sc.nextInt();
            int l = sc.nextInt();
            for(int k = 1; k <= compartimentos; k++){
                if(k == 1){
                    anterior = litrosm;
                    acumulado = litrosm;
                }else {
                    acumulado = acumulado + (anterior - l);
                    anterior = anterior - l;
                }
            }
            System.out.println(acumulado);
        }
    }
}