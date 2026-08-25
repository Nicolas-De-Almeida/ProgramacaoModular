import java.util.Scanner;

public class Questao10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double[][] matriz = new double[12][4];

        double[] totalMes = new double[12];
        double[] totalSemana = new double[4];

        double totalAno = 0;

        String[] meses = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", 
            "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

        for (int m = 0; m < 12; m++) {
            for (int s = 0; s < 4; s++) {
                System.out.println("Valor da semana " + (s + 1) + " do mes de " + meses[m] + ": ");

                double valor = entrada.nextDouble();

                matriz[m][s] = valor;
                totalMes[m] += valor;
                totalSemana[s] += valor;
                totalAno += valor;
            }
        }

        System.out.println("TOTAL POR MÊS");
        for (int m = 0; m < 12; m++) {
            System.out.println("Total do mes de " + meses[m] + " : $" + totalMes[m]);
        }

        System.out.println("TOTAL POR SEMANA NO ANO");
        for (int s = 0; s < 4; s++) {
            System.out.println("Total semana " + (1 + s) + " : $" + totalSemana[s]);
        }

        System.out.println("Total do ano: $" + totalAno);

        entrada.close();
    }
}