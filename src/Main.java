import models.Carro;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Carro[] carros = new Carro[50];

        System.out.println("Quantos carros deseja cadastrar? (max: 50): ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        if (quantidade > 50) {
            quantidade = 50;
            System.out.println("Quantidade máximo é 50. Usando 50 por padrão.");
        }

        for (int i = 0; i <= quantidade; i++) {
            System.out.println("\nCarro " + (i + 1));

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Preço: ");
            double preco = scanner.nextDouble();
            scanner.nextLine();

            carros[i] = new Carro(nome, preco);
        }

        double soma = 0;

        System.out.println("\n--- Lista de Carros ---");
        for (int i = 0; i < quantidade; i++) {
            System.out.println(carros[i].nome);
            soma += carros[i].preco;
        }

        System.out.println("\nQuantidade de carros: " + quantidade);
        System.out.println("Preço total: " + soma);

        scanner.close();
    }
}