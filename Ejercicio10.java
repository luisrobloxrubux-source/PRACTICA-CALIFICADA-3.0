public class Ejercicio10 {
    public static void main(String[] args) {

        String texto = "Java es un lenguaje muy potente";
        String[] palabras = texto.split(" ");

        for (String p : palabras) {
            if (p.length() < 3) {
                continue;
            }
            System.out.println(p);
        }
    }
}