import java.util.Scanner;
public class ej5 {

    public static void main(String [] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("A continuación me respondera a un cuestionario: ");

        System.out.print("Dime el dia 1 del 1 al 7: ");
        int dia1 = sc.nextInt();
        String texto1 = "";
        
        switch (dia1) {
            case 1: texto1 = "Lunes"; break;
            case 2: texto1 = "martes"; break;
            case 3: texto1 = "Miercoles"; break;
            case 4: texto1 = "Jueves"; break;
            case 5: texto1 = "Viernes"; break;
            case 6: texto1 = "Sabado"; break;
            case 7: texto1 = "Domingo";break;
        }

        System.out.print("Dime la hora del dia 1: ");
        int hora1 = sc.nextInt();


        System.out.print("Dime el dia 2 del 1 al 7: ");
        int dia2 = sc.nextInt();
        String texto2 = "";

        switch (dia1) {
            case 1: texto2 = "Lunes"; break;
            case 2: texto2 = "martes"; break;
            case 3: texto2 = "Miercoles"; break;
            case 4: texto2 = "Jueves"; break;
            case 5: texto2 = "Viernes"; break;
            case 6: texto2 = "Sabado"; break;
            case 7: texto2 = "Domingo";break;
        }

        System.out.print("Dime la hora del dia 2: ");
        int hora2 = sc.nextInt();

        int horas = 24 + (dia2 - dia1 -1) + (24- hora1) + hora2;

        System.out.printf("Entre las %d del %s y las %d del %s hay %d hora\n", hora1, texto1, hora2, texto2, horas);
        
    }
}