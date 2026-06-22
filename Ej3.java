import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, suma = 0;

        do {
            System.out.print("Ingresa un número (0 para salir): ");
            num = sc.nextInt();
            suma += num;
        } while (num != 0);

        System.out.println("Suma total: " + suma);
    }
}