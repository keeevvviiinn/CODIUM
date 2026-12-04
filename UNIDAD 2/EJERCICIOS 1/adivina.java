import java.util.Scanner;
public class adivina {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int num = (int) (Math.random() *100 + 1);
        int intentos = 7;
        int acierto = 0;

        while(intentos != 0 || acierto == 1){
            int eleccion = sc.nextInt();
            if(eleccion == num){
                System.out.println("Has acertado!");
                acierto++;
            }
            if(eleccion < num){
                System.out.print("Error, es un número mayor");
                intentos--;
            }else{
                System.out.println("Error, es un número menor");
                intentos--;
            }
        }
        if(intentos == 0){
            System.out.print("Has perdido.");
            System.out.println("El numero era: "+ num);
            System.out.print("PROGRAMA FINALIZADO");
        }else{
            System.out.print("PROGRAMA FINALIZADO");
        }
    }
}