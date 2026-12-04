import java.util.Scanner;
public class cadena1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escribeme una frase: ");
        String frase = sc.nextLine();

        int num = frase.length();

        System.out.println("La frase tiene "+num+" carácteres.");

        int espacio = 0;

        for(int i = 0; i < frase.length(); i++){
            if (frase.charAt(i) == ' '){
                espacio++;
            }
        }
        System.out.println("La frase tiene: "+espacio+" espacios.");

        int vocales = 0;

        for(int i = 0; i < frase.length(); i++){
            if (frase.charAt(i) == 'a' || frase.charAt(i) == 'e' ||
                frase.charAt(i) == 'i' || frase.charAt(i) == 'o' ||
                frase.charAt(i) == 'u' || frase.charAt(i) == 'A' ||
                frase.charAt(i) == 'E' || frase.charAt(i) == 'I' ||
                frase.charAt(i) == 'O' || frase.charAt(i) == 'U'){

                vocales++;
            }
        }
        System.out.println("La frase tiene: "+vocales+" vocales.");

        int mayusculas = 0;

        for(int i = 0; i < frase.length(); i++){
            if (frase.charAt(i) >=65 && frase.charAt(i) <=90 || frase.charAt(i) == 'Ñ' || frase.charAt(i) == 197){
                mayusculas++;
            }
        }
        System.out.println("La frase tiene: "+mayusculas+" mayusuclas.");
    }
}