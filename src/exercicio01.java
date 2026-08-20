import java.util.Locale;
import java.util.Scanner;

public class exercicio01 {
    public static void main(String[] args) {
        // Define o Locale para aceitar ponto como separador decimal (ex: 1.75)
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a sua idade: ");
        int idade = scanner.nextInt();

        System.out.print("Digite a sua altura (ex: 1.75): ");
        double altura = scanner.nextDouble();

        System.out.printf("Olá %s, você tem %d anos e %.2f metros de altura.%n", nome, idade, altura);

        scanner.close();
    }
}