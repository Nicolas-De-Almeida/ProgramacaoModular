import java.util.Scanner;

public class Questao7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double[] temperatura_media_mes = new double[12];

        double maior_temperatura = -Double.MAX_VALUE;
        int mes_maior = 0;
        double menor_temperatura = Double.MAX_VALUE;
        int mes_menor = 0;

        for (int i = 0; i < 12; i++) {
            System.out.println("Temperatura: ");
            double temperatura = entrada.nextDouble();

            temperatura_media_mes[i] = temperatura;
            if (temperatura > maior_temperatura) {
                maior_temperatura = temperatura;
                mes_maior = i;
            }
            if (temperatura < menor_temperatura) {
                menor_temperatura = temperatura;
                mes_menor = i;
            }
        }

        String[] meses = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", 
            "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

        System.out.println("Maior temperatura: " + maior_temperatura + " - Mês: " + meses[mes_maior]);
        System.out.println("Menor temperatura: " + menor_temperatura + " - Mês: " + meses[mes_menor]);

        entrada.close();
    }
}