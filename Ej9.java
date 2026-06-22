import java.util.Scanner;

public class Ej9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double precio, total = 0;
        int opcion;

        do {
            System.out.print("Ingresa precio del producto: ");
            precio = sc.nextDouble();
            total += precio;

            System.out.print("¿Agregar otro? (1=Sí / 0=No): ");
            opcion = sc.nextInt();

        } while (opcion == 1);

        System.out.println("Total a pagar: " + total);
    }
}
