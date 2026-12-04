import java.util.Scanner;
public class Radio {
    static final double PI = 3.141592;
    public static double Area (double radio) {
        return PI * radio * radio;
    }
    public static double Circunferencia (double radio) {
        return 2 * PI * radio;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            double radio = sc.nextDouble();
            double area = Area(radio);
            double longitud = Circunferencia(radio);

                System.out.println("El área es: "+area);
                System.out.println("La longitud es: "+longitud);
    }
}