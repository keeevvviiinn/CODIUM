import java.util.Scanner;
public class ej158 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for(int i = 1; i <= casos; i++) {

            int nmuros = sc.nextInt();
            int anterior = 0;
            int arriba = 0;
            int abajo = 0;

            for(int j = 1; j <= nmuros; j++) {

               int altura = sc.nextInt();

               if(anterior == 0){
                anterior = altura;
               }else if(anterior < altura) {
                anterior = altura;
                arriba ++;
               }else if(anterior > altura){
                anterior = altura;
                abajo++;
               }else {}
            }
            System.out.println(arriba+" "+abajo);
        }
    }
}