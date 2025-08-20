import java.util.Scanner;

public class exe01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número de elementos: ");
        int n = scanner.nextInt();

        if (n == 1) {
            System.out.println("O array é serrilhado.");
            return;
        }

        int[] array = new int[n];

        System.out.println("Digite os elementos do array:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        if (isZigZag(array)) {
            System.out.println("O array é serrilhado.");
        } else {
            System.out.println("O array não é serrilhado.");
        }

        scanner.close();
    }

    public static boolean isZigZag(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i] == array[i - 1]) {
                return false;
            }

            if (i % 2 == 1) {
                if (array[i] < array[i - 1]) {
                    return false;
                }
            } else {
                if (array[i] > array[i - 1]) {
                    return false;
                }
            }
        }
        return true;
    }
}
