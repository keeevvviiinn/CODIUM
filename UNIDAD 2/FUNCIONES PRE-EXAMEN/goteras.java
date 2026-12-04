import java.util.Scanner;
public class goteras {
    static Scanner sc = new Scanner(System.in);

    static void tiempo(int segundos){
        int min = 0;
        int hora = 0;
        int segs = segundos;

        while(segs >= 60){
            if(segs >= 60){
            segs = segs - 60;
            min++;
            }
            if(min >= 60){
                min = 0;
                hora++;
            }
        }

        System.out.printf("%02d:%02d:%02d%n", hora, min, segs);
    }
    
    public static void main(String[] args) {
        
        int ncasos = sc.nextInt();

        for(int i = 1; i <= ncasos; i++){
          int segundos = sc.nextInt();
          
          tiempo(segundos);
        }
    }
}
