import java.util.Scanner;
public class ej3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = (int) (Math.random() * 3) +1;

        switch (r){
            case 1:
                int piedra = sc.nextInt();
                System.out.print("La máquina ya eligo.");
            case 2:
                int papel = sc.nextInt(); 
                System.out.print("La máquina ya eligo.");
            case 3:
                int tijera = sc.nextInt();
                System.out.print("La máquina ya eligo.");
        }

        System.out.print("Elige: 1, 2 o 3.");
        int eleccion1 = sc.nextInt();

        String piedra;
        String papel;
        String tijera;

        switch (eleccion1){
            case 1:
                int piedra = sc.nextInt();
                System.out.print("Has elegido piedra.");
                if(r == piedra){
                    System.out.print("Empate.");
                }else if(r == papel){
                    System.out.print("La máquina eligió papel, has perdido, ganador: Máquina.");
                }else if(r == tijera){
                    System.out.print("La máquina eligió tijera, has ganado, gandor: Usuario.");
                }
            case 2:
                int papel = sc.nextInt(); 
                System.out.print("Has elegido papel.");
                if(r == piedra){
                    System.out.print("La máquina eligió piedra, has ganado, gandor: Usuario.");
                }else if(r == papel){
                    System.out.print("Empate.");
                }else if(r == tijera){
                    System.out.print("La máquina eligió tijera, has perdido, gandor: Máquina.");
                }
            case 3:
                int tijera = sc.nextInt();
                System.out.print("Has elegido tijera.");
                if(r == piedra){
                    System.out.print("La máquina eligió piedra, has perdido, gandor: Máquina.");
                }else if(r == papel){
                    System.out.print("La máquina eligió papel, has ganado, gandor: Usuario.");
                }else if(r == tijera){
                    System.out.print("Empate.");
                }
        }
        
    }
    
}