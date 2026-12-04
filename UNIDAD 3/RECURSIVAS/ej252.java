import java.util.Scanner;
public class ej252 {
    static Scanner sc = new Scanner(System.in);

    static boolean palindromo(String frase){

        System.out.println(frase);

        if(frase.length() == 1 || frase.length() == 0){
            return true;
        }

        if(frase.charAt(0) == frase.charAt(frase.length() -1)){
            return palindromo(frase.substring(1,frase.length()-1));
        }

        return false;
    }

    public static void main(String[] args) {

        String frase = sc.nextLine();
        while(!frase.equals("XXX")){
            frase = frase.replace(" ", "");
            frase = frase.toLowerCase();
            palindromo(frase);

            if(palindromo(frase)){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }

            frase = sc.nextLine();
        }
    }
}
