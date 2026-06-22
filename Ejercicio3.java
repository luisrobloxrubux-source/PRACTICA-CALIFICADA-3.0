public class Ejercicio3 {
    public static void main(String[] args) {

        int[] numeros = {3, 7, 10, 15, 20, 25};
        int buscar = 15;
        boolean encontrado = false;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
                break;
            }
        }

        System.out.println(encontrado ? "Encontrado" : "No encontrado");
    }
}