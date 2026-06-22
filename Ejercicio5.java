import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String texto;

        while (true) {
            System.out.print("Escribe algo (salir para terminar): ");
            texto = sc.nextLine();

            if (texto.equalsIgnoreCase("salir")) {
                break;
            }

            System.out.println("Ingresaste: " + texto);
        }

        System.out.println("Programa finalizado");
    }
}