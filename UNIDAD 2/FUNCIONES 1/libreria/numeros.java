package libreria;
public class numeros {

    public static double potencia(double base, int exponente) {
        if (exponente == 0) {
            return 1;
        }

        double resultado = 1;
        int expPositivo = Math.abs(exponente);

        for (int i = 0; i < expPositivo; i++) {
            resultado = resultado * base;
        }

        if (exponente < 0) {
            return 1.0 / resultado;
        }
        return resultado;
    }

    public static int cuentaDigitos(long numero) {
        String texto = String.valueOf(Math.abs(numero));
        int contador = 0;
        for (int i = 0; i < texto.length(); i++) {
            contador++;
        }
        return contador;
    }

    public static long volteaNum(long numero) {
        int signo = (numero < 0) ? -1 : 1;
        String texto = String.valueOf(Math.abs(numero));
        String invertido = "";

        for (int i = 0; i < texto.length(); i++) {
            invertido = texto.charAt(i) + invertido; // Inserta al principio
        }

        return Long.parseLong(invertido) * signo;
    }

    public static boolean esCapicua(long numero) {
        if (numero < 0) {
            return false;
        }
        return numero == volteaNum(numero);
    }

    public static boolean esPrimo(long numero) {
        for (long i = 2; i < numero; i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static long siguientePrimo(long numero) {
        long candidato = numero + 1;
        while (!esPrimo(candidato)) {
            candidato++;
        }
        return candidato;
    }

    public static long anteriorPrimo(long numero) {
        long candidato = numero - 1;
        while (candidato > 1 && !esPrimo(candidato)) {
            candidato--;
        }

        if (candidato <= 1) {
            return -1;
        }
        return candidato;
    }

    public static long uneNumeros(long num1, long num2) {
        String union = String.valueOf(num1) + String.valueOf(num2);
        return Long.parseLong(union);
    }

    public static long ordenaDigitos(long numero) {
        String texto = String.valueOf(Math.abs(numero));
        char[] digitos = texto.toCharArray();

        for (int i = 0; i < digitos.length - 1; i++) {
            for (int j = 0; j < digitos.length - 1 - i; j++) {
                if (digitos[j] > digitos[j + 1]) {
                    char temp = digitos[j];
                    digitos[j] = digitos[j + 1];
                    digitos[j + 1] = temp;
                }
            }
        }

        String ordenado = new String(digitos);
        return Long.parseLong(ordenado);
    }
}