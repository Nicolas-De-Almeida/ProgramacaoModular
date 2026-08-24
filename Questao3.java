import java.util.Scanner;

public class Questao3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a quantidade de alunos: ");
        int n = entrada.nextInt();

        int[] progModular = new int[n];
        int[] calculo = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Aluno " + (i + 1) + ": ");
            progModular[i] = entrada.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Aluno " + (i + 1) + ": ");
            calculo[i] = entrada.nextInt();
        }

        System.out.println("Alunos matriculados em ambas as disciplinas:");
        boolean encontrouIntersecao = false;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (progModular[i] == calculo[j]) {
                    System.out.println("Matrícula: " + progModular[i]);
                    encontrouIntersecao = true;
                    break;
            }
        }

        if (!encontrouIntersecao) {
            System.out.println("Nenhum aluno encontrado.");
        }

        entrada.close();
        }
    }
}