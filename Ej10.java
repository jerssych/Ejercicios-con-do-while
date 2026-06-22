import java.util.Scanner;

public class Ej10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.print("Ingresa temperatura en Celsius: ");
            double c = sc.nextDouble();

            double f = (c * 9 / 5) + 32;
            System.out.println("Fahrenheit: " + f);

            System.out.print("¿Continuar? (1=Sí / 0=No): ");
            opcion = sc.nextInt();

        } while (opcion == 1);

        System.out.println("Programa finalizado");
    }
}