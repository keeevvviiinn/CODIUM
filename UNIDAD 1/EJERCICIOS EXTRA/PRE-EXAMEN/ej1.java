import java.util.Scanner;
public class ej1 {

    public static void main(String [] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Dime la cantidad de participantes ");
        int p = sc.nextInt();

        System.out.print("Dime la cantidad de tiros que se ha hecho: ");
        int t = sc.nextInt();

        if(p <= 0 || t <= 0){
            System.out.print("No se puede relizar el calculo");
            return;
        }

        for(int i = 0; i <= p; i++){

            int anterior = 0;
            int veces = 0;

            for( int j = 0; j <= t ; j++){
                System.out.print("Dime la cantidad de puntos que saco el praticipante del 1 al 20");
                int dardo = sc.nextInt();
                if(dardo < 1 || dardo > 20){
                    System.out.print("Error.");
                    return;
                }
                dardo = dardo + dardo;

                if(anterior < dardo){
                    veces++;
                }
                anterior = dardo;
            }
            if(veces == t){
            System.out.print("PREMIO.");
        }else{
            System.out.print("VUELVE A INTENTARLO.");
        }
        }

    }
}