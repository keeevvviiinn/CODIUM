import java.util.Scanner;
public class calculos {
    static Scanner sc = new Scanner(System.in);
    static void menu(){
        System.out.println("Menú de Operaciónes");
        System.out.println("1. SUMA");
        System.out.println("2. RESTA");
        System.out.println("3. PRODUCTO");
        System.out.println("4. DIVISION");
        System.out.println("5. POTENCIA");
        System.out.print("ELIGE: ");
    }
    static int valor(){
        System.out.println("Dime un valor");
        int a = sc.nextInt();
        System.out.println("Dime otro valor");
        int b = sc.nextInt();
        return (a)+(b);
    }
    static int suma(int a, int b){
        return a + b;
    }
    static int resta(int a, int b){
        return a - b;
    }
    static int producto(int a, int b){
        return a * b;
    }
    static int division(int a, int b){
        return a / b;
    }
    static int potencia(int a, int b){
        int resultado = 1;
        for(int i = 0; i < b; i++){
            resultado = resultado * a;
        }
        return resultado;
    }
    public static void main(String[] args) {
        int a = valor();
        int b = valor();
        menu();
        int opcion = sc.nextInt();
        switch(opcion){
            case 1: suma(a,b);break;
            case 2: resta(a,b);break;
            case 3: producto(a,b);break;
            case 4: division(a,b);break;
            case 5: potencia(a,b);break;
            default: System.out.println("Error.");
        }
    }
}