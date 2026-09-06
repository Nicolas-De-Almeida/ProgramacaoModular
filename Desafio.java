import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        char[] times = {
            'A', 'B', 'C', 'D',
            'E', 'F', 'G', 'H',
            'I', 'J', 'K', 'L',
            'M', 'N', 'O', 'P'
        };

        char[] vencedores = new char[15];

        // Jogos 1 a 8
        for (int i = 0; i < 8; i++) {

            int M = entrada.nextInt();
            int N = entrada.nextInt();

            if (M > N) {
                vencedores[i] = times[i * 2];
            } else {
                vencedores[i] = times[i * 2 + 1];
            }
        }

        // Jogo 9
        int M = entrada.nextInt();
        int N = entrada.nextInt();

        if (M > N)
            vencedores[8] = vencedores[0];
        else
            vencedores[8] = vencedores[1];

        // Jogo 10
        M = entrada.nextInt();
        N = entrada.nextInt();

        if (M > N)
            vencedores[9] = vencedores[2];
        else
            vencedores[9] = vencedores[3];

        // Jogo 11
        M = entrada.nextInt();
        N = entrada.nextInt();

        if (M > N)
            vencedores[10] = vencedores[4];
        else
            vencedores[10] = vencedores[5];

        // Jogo 12
        M = entrada.nextInt();
        N = entrada.nextInt();

        if (M > N)
            vencedores[11] = vencedores[6];
        else
            vencedores[11] = vencedores[7];

        // Jogo 13
        M = entrada.nextInt();
        N = entrada.nextInt();

        if (M > N)
            vencedores[12] = vencedores[8];
        else
            vencedores[12] = vencedores[9];

        // Jogo 14
        M = entrada.nextInt();
        N = entrada.nextInt();

        if (M > N)
            vencedores[13] = vencedores[10];
        else
            vencedores[13] = vencedores[11];

        // Jogo 15
        M = entrada.nextInt();
        N = entrada.nextInt();

        if (M > N)
            vencedores[14] = vencedores[12];
        else
            vencedores[14] = vencedores[13];

        System.out.println(vencedores[14]);

        entrada.close();
    }
}