import java.util.Scanner;

public class Ej7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota, suma = 0;
        int contador = 0;
        String continuar;

        do {
            System.out.print("Ingresa nota: ");
            nota = sc.nextDouble();
            suma += nota;
            contador++;

            System.out.print("¿Deseas continuar? (s/n): ");
            continuar = sc.next();
        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("Promedio: " + (suma / contador));
    }
}
