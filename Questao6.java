import java.util.Scanner;

public class Questao6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] gabarito = new String[8];

        for (int i = 0; i < 8; i++) {
            System.out.println("Resposta Questao " + (1 + i) + ": ");
            String resposta = entrada.next();
            gabarito[i] = resposta;
        }

        System.out.println("Quantidade alunos: ");
        int totalAlunos = entrada.nextInt();

        int[][] turma = new int[totalAlunos][2];

        System.out.println("Numero do aluno: ");
        int numero = entrada.nextInt();

        int aprovados = 0;
        int posicao = 0;

        while (numero != -1 && posicao < totalAlunos) {
            turma[posicao][0] = numero;

            int pontuacao = 0;

            for (int notas = 0; notas < 8; notas++) {
                System.out.println("Resposta do aluno questao " + (1 + notas) + ": ");
                String marcou = entrada.next();
                if (gabarito[notas].equalsIgnoreCase(marcou)) {
                    pontuacao++;
                }
            }

            turma[posicao][1] = pontuacao;

            if (pontuacao >= 6) {
                aprovados++;
            }

            posicao++;

            if (posicao < totalAlunos) {
                System.out.println("Numero do aluno: ");
                numero = entrada.nextInt();
            }
        }

        double media = 0;
        if (posicao > 0) {
            media = (aprovados * 100.0) / posicao;
        }

        System.out.println("Porcentagem aprovados: " + media + "%");

        for (int i = 0; i < posicao; i++) {
            System.out.println("Numero aluno: " + turma[i][0] + " / Pontuacao: " + turma[i][1]);
        }

        entrada.close();
    }
}