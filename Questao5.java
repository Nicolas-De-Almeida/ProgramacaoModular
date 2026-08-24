import java.util.Scanner;

public class Questao5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int maior_idade = 0;
        int menor_idade = 150;

        int feminino = 0;

        System.out.println("Idade: ");
        int idade = entrada.nextInt();

        while (idade != -1) {
            if (idade > maior_idade) {
                maior_idade = idade;
            }
            if (idade < menor_idade) {
                menor_idade = idade;
            }

            entrada.nextLine();

            System.out.println("Masculino ou Feminino: ");
            String habitante = entrada.nextLine();

            System.out.println("Cor dos olhos: ");
            String olhos = entrada.nextLine();

            System.out.println("Cor do cabelo: ");
            String cabelo = entrada.nextLine();

            if ((idade >= 18 && idade <= 35) && habitante.equalsIgnoreCase("Feminino") && olhos.equalsIgnoreCase("Verde") && cabelo.equalsIgnoreCase("Louros")) {
                feminino++;
            }

            System.out.println("Idade: ");
            idade = entrada.nextInt();
        }

        System.out.println("Maior idade: " + maior_idade);
        System.out.println("Menor idade: " + menor_idade);
        System.out.println("Habitantes com as caracteriscas: " + feminino);

        entrada.close();
    }
}