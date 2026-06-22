import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n1. Saludar");
            System.out.println("2. Mostrar número");
            System.out.println("0. Salir");
            System.out.print("Elige: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Hola!");
                    break;
                case 2:
                    System.out.println("Número: 123");
                    break;
            }
        } while (opcion != 0);

        System.out.println("Programa terminado");
    }
}