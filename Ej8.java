import java.util.Scanner;

public class Ej8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, intentos = 0;

        do {
            System.out.print("Ingresa número entre 1 y 10: ");
            num = sc.nextInt();
            intentos++;
        } while (num < 1 || num > 10);

        System.out.println("Intentos realizados: " + intentos);
    }
}