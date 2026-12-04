import java.util.Scanner;

public class a678 {

    static Scanner sc = new Scanner(System.in);

    static String elahorcado(String adivina, String letras) {

        int fallos = 0;

        char[] palabra = adivina.toCharArray();
        boolean[] descubiertas = new boolean[palabra.length];
        boolean[] usadas = new boolean[26];

        for (int i = 0; i < letras.length(); i++) {

            char letra = letras.charAt(i);

            if (usadas[letra - 'a']) {
                continue;
            }

            usadas[letra - 'a'] = true;

            boolean encontrada = false;

            for (int j = 0; j < palabra.length; j++) {

                if (palabra[j] == letra) {
                    descubiertas[j] = true;
                    encontrada = true;
                }
            }
            if (!encontrada) {
                fallos++;
            }
            if (fallos >= 7) {
                return "AHORCADO";
            }

            boolean terminado = true;

            for (int j = 0; j < descubiertas.length; j++) {
                if (!descubiertas[j]) {
                    terminado = false;
                    break;
                }
            }
            if (terminado) {
                return "SALVADO";
            }
        }
        return "COLGANDO";
    }

    public static void main(String[] args) {

        String adivina = sc.next();

        while (!adivina.equals(".")) {

            String letras = sc.next();

            System.out.println(elahorcado(adivina, letras));

            adivina = sc.next();
        }
    }
}