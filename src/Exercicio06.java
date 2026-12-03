public class Exercicio06 {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30};
        numeros[1] = 99;

        for (int numero : numeros) {
            System.out.println(numero);
        }
    }
}
