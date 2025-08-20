import java.util.Scanner;

public class exe02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número de elementos: ");
        int n = scanner.nextInt();

        int[] array = new int[n];

        System.out.println("Digite os elementos do array:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        if (isPalindromo(array)) {
            System.out.println("O array é palíndromo.");
        } else {
            System.out.println("O array não é palíndromo.");
        }

        scanner.close();
    }

    public static boolean isPalindromo(int[] array) {
        int n = array.length;

        for (int i = 0; i < n / 2; i++) {
            if (array[i] != array[n - 1 - i]) {
                return false;
            }
        }
        return true;
    }
}
