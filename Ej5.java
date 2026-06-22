import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = (int)(Math.random() * 10) + 1;
        int intento;

        do {
            System.out.print("Adivina el número (1-10): ");
            intento = sc.nextInt();

            if (intento < numero) {
                System.out.println("Muy bajo");
            } else if (intento > numero) {
                System.out.println("Muy alto");
            }

        } while (intento != numero);

        System.out.println("¡Correcto!");
    }
}
