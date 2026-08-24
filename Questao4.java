import java.util.Scanner;

public class Questao4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Quantos elementos para X: ");
        int n = entrada.nextInt();

        int[] X = new int[n];

        System.out.println("Quantos elementos para Y: ");
        int m = entrada.nextInt();

        int[] Y = new int[m];

        for (int i = 0; i < X.length; i++) {
            System.out.println("Numeros: ");
            int numerox = entrada.nextInt();
            X[i] = numerox;
        }

        for (int i = 0; i < Y.length; i++) {
            System.out.println("Numeros: ");
            int numeroy = entrada.nextInt();
            Y[i] = numeroy;
        }

        int XY = X.length + Y.length;
        int[] Z = new int[XY];

        int k = 0;

        for (int i = 0; i < X.length; i++) {
            Z[k] = X[i];
            k++;
        }

        for (int i = 0; i < Y.length; i++) {
            boolean diferente = true;
            for (int j = 0; j < k; j++) {
                if (Y[i] == Z[j]) {
                    diferente = false;
                    break;
                }
            }
            if (diferente) {
                Z[k] = Y[i];
                k++;
            }
        }

        System.out.println("Vetor Z:");
        for (int i = 0; i < k; i++) {
            System.out.println(Z[i]);
        }

        entrada.close();
    }
}