import java.util.Scanner;
public class a171 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int montañas = sc.nextInt();
        int mayor = -1;
        int posicion = 0;
        while(sc.hasNext()){
            int[] altura = new int[montañas];
            for(int i = 0; i < altura.length; i++){
                altura[i] = sc.nextInt();
            }
            for(int i = altura.length -1; i >= 0; i--){
                if(altura[i] > mayor){
                    mayor = altura[i];
                    posicion++;
                }
            }
           }
        System.out.println(posicion);
    }
}