import java.util.Scanner;
public class a717 {

    static boolean diversidad(String fecha){

        String tiempo = fecha.replace(" ", "");

        boolean divertido = true;

        tiempo.substring(0,3).equals(tiempo.substring(3,6));

        int[] datos = new int[tiempo.length()];

        int contador = 0;

        int total = 0;

        for (int i = 0; i < tiempo.length(); i++) {
            for (int j = 0; j < datos.length; j++) {
                if(datos[j] == i){
                    contador++;
                }
                if(contador % 2 == 0){
                total++;
                }
            }
        }

        if(total == 3){
            return divertido;
        }else{
            return divertido = false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int num = sc.nextInt();

        for (int i = 0; i < num; i++) {
            String fecha = sc.next();
            if(diversidad(fecha)){
                System.out.println("DIVERTIDO");
            }else if(diversidad(fecha) == false){
                System.out.println("INSULTOS");
            }
        }
    }
}