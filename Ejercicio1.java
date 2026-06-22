public class Ejercicio1 {
    public static void main(String[] args) {

        for (int i = 1; i <= 50; i++) {
            if (i == 30) {
                break;
            }
            System.out.println(i);
        }

        System.out.println("Se detuvo en 30");
    }
}