import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String pass;

        do {
            System.out.print("Ingresa contraseña: ");
            pass = sc.nextLine();
        } while (!pass.equals("1234"));

        System.out.println("Acceso concedido");
    }
}