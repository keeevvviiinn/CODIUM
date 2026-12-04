import java.util.Scanner;
public class disfrazes {

    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()){

            String linea = sc.nextLine();
            String[] palabras = linea.split(" ");
            int contador = 0;

            for (int i = 0; i < palabras.length; i++) {
                if (palabras[i].contains("B") &&
                    palabras[i].contains("E") &&
                    palabras[i].contains("F")){

                        contador++;
                    }
            }

            System.out.println(contador);
        }
    }
    
}