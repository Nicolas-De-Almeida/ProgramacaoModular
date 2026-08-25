import java.util.Scanner;

public class Questao9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] vetorNumeros = new int[6];

        for (int i = 0; i < 6; i++) {
            System.out.println("Seu numero: ");
            int numero = entrada.nextInt();
            vetorNumeros[i] = numero;
        }

        int pares = 0;
        int impares = 0;

        System.out.println("RELATORIO");
        System.out.println("Os numeros pares sao:");
        for (int i = 0; i < 6; i++) {
            if (vetorNumeros[i] % 2 == 0) {
                System.out.println("numero " + vetorNumeros[i] + " na posicao " + (i + 1));
                pares += vetorNumeros[i];
            }
        }
        System.out.println("Soma dos pares = " + pares);

        System.out.println("Os numeros impares sao:");
        for (int i = 0; i < 6; i++) {
            if (vetorNumeros[i] % 2 != 0) {
                System.out.println("numero " + vetorNumeros[i] + " na posicao " + (i + 1));
                impares++;
            }
        }
        System.out.println("Quantidade de impares = " + impares);

        entrada.close();
    }
}