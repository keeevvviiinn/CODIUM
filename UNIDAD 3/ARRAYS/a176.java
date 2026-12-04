import java.util.Scanner;

public class a176 {

    static int bombas(char[][] b) {

        int total = 0;

        for (int i = 1; i < b.length - 1; i++) {
            for (int j = 1; j < b[i].length - 1; j++) {
                if (b[i][j] == '-') {
                    int bomb = 0;
                    for (int l = i - 1; l <= i + 1; l++) {
                        for (int k = j - 1; k <= j + 1; k++) {
                            if (b[l][k] == '*') {
                                bomb++;
                            }
                        }
                    }
                    if (bomb >= 6) {
                        total++;
                    }
                }
            }
        }

        return total;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt();
        int h = sc.nextInt();

        while (h != 0 && v != 0) {

            char[][] b = new char[h][v];

            for (int i = 0; i < b.length; i++) {

                String linea = sc.next();

                for (int j = 0; j < b[i].length; j++) {
                    b[i][j] = linea.charAt(j);
                }
            }

            System.out.println(bombas(b));

            h = sc.nextInt();
            v = sc.nextInt();
        }
    }
}