public class Exercicio03 {
    public static void main(String[] args) {
        for (int numero = 1; numero <= 20; numero++) {
            if (numero % 4 == 0) {
                continue;
            }
            System.out.println(numero);
        }
    }
}
