public class Ejercicio9 {
    public static void main(String[] args) {

        for (int i = 1; i <= 100; i++) {
            if (i % 17 == 0 && i != 17) {
                break;
            }
            System.out.println(i);
        }
    }
}