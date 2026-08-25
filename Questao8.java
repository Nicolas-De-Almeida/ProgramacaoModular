import java.util.Scanner;

public class Questao8 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double[] precoUnitario = new double[10];
        int[] quantidadeVendida = new int[10];
        double[] valorTotal = new double[10];
        
        int maiorQuantidade = -1;
        int posicao = 0;
        double totalVendas = 0;
        double comissao = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("Valor unitario do objeto: ");
            double valor = entrada.nextDouble();
            precoUnitario[i] = valor;

            System.out.println("Quantidade vendida do objeto: ");
            int quantidade = entrada.nextInt();
            quantidadeVendida[i] = quantidade;

            double total = valor * quantidade;
            valorTotal[i] = total;
            totalVendas += total;

            if (quantidade > maiorQuantidade) {
                maiorQuantidade = quantidade;
                posicao = i;
            }
        }   

        comissao = totalVendas * 0.05;

        System.out.println("--- RELATORIO DE VENDAS ---");
        for (int i = 0; i < 10; i++) {
            System.out.println("Quantidade vendida: " + quantidadeVendida[i]);
            System.out.println("Valor unitario: $" + precoUnitario[i]);
            System.out.println("Valor total: $" + valorTotal[i]);
            System.out.println("---------------------------");
        }

        System.out.println("Valor total das vendas: $" + totalVendas);
        System.out.println("Valor da comissao: $" + comissao);
        System.out.println("Valor do objeto mais vendido: $" + precoUnitario[posicao]);
        System.out.println("Posicao no vetor: " + posicao);

        entrada.close();
    }
}