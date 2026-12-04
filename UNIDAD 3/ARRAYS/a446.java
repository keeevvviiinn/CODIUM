import java.util.Scanner;

public class a446 {

    static Scanner sc = new Scanner(System.in);

    static boolean frase(String f){

        String[] nombres = f.split(" ");
        boolean abuela = false;

        int num = Integer.valueOf(nombres[1]);

        if (num == 1){
            abuela = false;
        }else if(nombres[0].equals(nombres[num+1])){
            abuela = true;
        }

        return abuela;

    }
    
    public static void main(String[] args) {

        int casos = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= casos; i++){
            String f = sc.nextLine();

            if(frase(f) == true){
                System.out.println("VERDADERA");
            }else{
                System.out.println("FALSA");
            }
        }
    }
}